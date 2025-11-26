package com.amagana.smartLibrary.books.infrastructure.batch.Job;

import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.infrastructure.adapters.BookMapperAdapter;
import com.amagana.smartLibrary.books.infrastructure.batch.BookJsonDto;
import com.amagana.smartLibrary.books.infrastructure.batch.JobLoggingListener;
import com.amagana.smartLibrary.books.infrastructure.batch.StepLoggingListener;
import com.amagana.smartLibrary.books.infrastructure.batch.processor.BookCsvProcessor;
import com.amagana.smartLibrary.books.infrastructure.batch.reader.BookCsvReader;
import com.amagana.smartLibrary.books.infrastructure.batch.witer.BookCsvWriter;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntityRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BookCsvFtpJob {

    private final BookMapperAdapter bookMapperAdapter;

    public BookCsvFtpJob(BookMapperAdapter bookMapperAdapter) {
        this.bookMapperAdapter = bookMapperAdapter;
    }

    @StepScope  //rend le bean lazy pour eviter qu'il demarrare quand spring demarre
    @Bean
    public BookCsvReader reader(
            @Value("#{jobParameters['filePath']}") String filePath) {
        return new BookCsvReader(new FileSystemResource(filePath));
    }

    @Bean
    @StepScope
    public BookCsvProcessor processorCsvFtp() {
        return new BookCsvProcessor();
    }

    @Bean
    @StepScope
    public BookCsvWriter bookWriter(BookEntityRepository bookRepository) {
        return new BookCsvWriter(bookRepository, bookMapperAdapter);
    }

    @Bean
    public Step importCsvStep(JobRepository jobRepository,
                           PlatformTransactionManager transactionManager,
                           StepLoggingListener stepLoggingListener, BookCsvWriter bookCsvWriter,
                              BookCsvReader bookCsvReader) {
        return new StepBuilder("bookCsvStep", jobRepository)
                .<BookJsonDto, BookCommand>chunk(10, transactionManager)
                .reader(bookCsvReader)
                .processor(processorCsvFtp())
                .writer(bookCsvWriter)
                .faultTolerant()
                .retry(Exception.class)
                .retryLimit(3)
                .listener(stepLoggingListener)
                .build();
    }

    @Bean
    public Job bookCsvJob(JobRepository jobRepository, Step importCsvStep, JobLoggingListener jobLoggingListener) {
        return new JobBuilder("bookCsvFtpJob", jobRepository)
                .listener(jobLoggingListener)
                .start(importCsvStep)
                .build();
    }
}
