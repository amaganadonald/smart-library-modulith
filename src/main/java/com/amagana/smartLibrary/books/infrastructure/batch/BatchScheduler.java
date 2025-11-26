package com.amagana.smartLibrary.books.infrastructure.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameter;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

//@Configuration
public class BatchScheduler {

    private final JobLauncher jobLauncher;
    private final Job bookJob;

    public BatchScheduler(
            @Qualifier("jobLauncher") JobLauncher jobLauncher,
            @Qualifier("bookJob") Job bookJob
    ) {
        this.jobLauncher = jobLauncher;
        this.bookJob = bookJob;
    }

    /*@Scheduled(fixedDelay = 180000) //120000 2 minutes
    public void runJob() throws Exception {
        Map<String, JobParameter<?>> params = new HashMap<>();

        params.put("timestamp", new JobParameter<>(System.currentTimeMillis(), Long.class));

        JobParameters jobParameters = new JobParameters(params);

        jobLauncher.run(bookJob, jobParameters);
    }*/

    //@Bean
    CommandLineRunner commandLineRunner() {
        return args -> {
            JobParametersBuilder jobParameters = new JobParametersBuilder();
            jobParameters.addJobParameter("timestamp",  new JobParameter<>(System.currentTimeMillis(), Long.class));
            jobLauncher.run(bookJob, jobParameters.toJobParameters());
        };
    }
}

