package com.amagana.smartLibrary.books.infrastructure.batch;

import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntity;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntityRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.batch.item.json.JacksonJsonObjectReader;
import org.springframework.batch.item.json.JsonItemReader;
import org.springframework.batch.item.json.builder.JsonItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BookItemReader {

    private final BookEntityRepository bookEntityRepository;

    public BookItemReader(BookEntityRepository bookEntityRepository) {
        this.bookEntityRepository = bookEntityRepository;
    }

    @Bean
    public JsonItemReader<BookJsonDto> itemReader() {
        return new JsonItemReaderBuilder<BookJsonDto>()
                .name("jsonBookReader")
                .jsonObjectReader(new JacksonJsonObjectReader<>(BookJsonDto.class))
                .resource(new ClassPathResource("books_10000.json"))
                .build();
    }

    @Bean
    public BookItemProcessor processor() {
        return new BookItemProcessor();
    }


    @Bean
    public RepositoryItemWriter<BookEntity> writerBook() {
        RepositoryItemWriter<BookEntity> bookRepositoryItemWriter = new RepositoryItemWriter<>();
        bookRepositoryItemWriter.setRepository(bookEntityRepository);
        bookRepositoryItemWriter.setMethodName("save");
        return bookRepositoryItemWriter;
    }

    @Bean
    public Step importStep(JobRepository jobRepository,
                           PlatformTransactionManager platformTransactionManager,
                           StepLoggingListener stepLoggingListener, BookItemWriter writer) {
        return new StepBuilder("bookStep", jobRepository)
                .<BookJsonDto, BookCommand>chunk(10, platformTransactionManager)
                .reader(itemReader())
                .processor(processor())
                .writer(writer)
                .faultTolerant()
                .retry(Exception.class)
                .retryLimit(3)
                .listener(stepLoggingListener)
                .build();
    }



    private LineMapper<Book> lineMapper() {
        DefaultLineMapper<Book> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
        lineTokenizer.setDelimiter(",");
        lineTokenizer.setStrict(false);
        lineTokenizer.setNames("id", "firstName", "lastName");
        BeanWrapperFieldSetMapper<Book> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(Book.class);
        lineMapper.setLineTokenizer(lineTokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);
        return lineMapper;
    }

    @Bean
    public Job bookJob(JobRepository jobRepository, Step importStep, JobLoggingListener jobLoggingListener) {
        return new JobBuilder("bookJob", jobRepository)
                .listener(jobLoggingListener)
                .start(importStep)
                .build();
    }
}
