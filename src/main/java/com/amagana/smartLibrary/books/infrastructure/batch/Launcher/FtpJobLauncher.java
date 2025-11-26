package com.amagana.smartLibrary.books.infrastructure.batch.Launcher;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.LocalDateTime;

@Slf4j
@Component
public class FtpJobLauncher {

    private static final Logger log = LoggerFactory.getLogger(FtpJobLauncher.class);
    private final JobLauncher jobLauncher;
    private final Job bookCsvFtpJob;

    public FtpJobLauncher(JobLauncher jobLauncher,@Qualifier("bookCsvJob") Job bookCsvFtpJob) {
        this.jobLauncher = jobLauncher;
        this.bookCsvFtpJob = bookCsvFtpJob;
    }

    @ServiceActivator(inputChannel = "ftpChannel")
    public void triggerBatchJob(File file) throws Exception {
        log.info("=== FTP File Downloaded ===");
        log.info("File name: '{}', path: '{}', size: {} bytes",file.getName(), file.getAbsolutePath(),file.getTotalSpace());
        JobParametersBuilder jobParametersBuilder = new JobParametersBuilder();
        jobParametersBuilder.addJobParameter("filePath", file.getAbsolutePath(), String.class);
        jobParametersBuilder.addJobParameter("jobRun", LocalDateTime.now(), LocalDateTime.class);
        jobLauncher.run(bookCsvFtpJob, jobParametersBuilder.toJobParameters());
    }
}
