package com.amagana.smartLibrary.books.infrastructure.batch;

import com.amagana.smartLibrary.shared.mails.EmailService;
import jakarta.mail.MessagingException;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class JobLoggingListener implements JobExecutionListener {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(JobLoggingListener.class);

    private final EmailService emailService;

    public JobLoggingListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public void beforeJob(JobExecution jobExecution) {
        log.info("➡️  Job {} STARTING with params: {}",
                jobExecution.getJobInstance().getJobName(),
                jobExecution.getJobParameters());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        log.info("⬅️  Job {} FINISHED with status: {}",
                jobExecution.getJobInstance().getJobName(),
                jobExecution.getStatus());

        if (jobExecution.getStatus() == BatchStatus.FAILED) {
            jobExecution.getAllFailureExceptions()
                    .forEach(ex -> log.error("❌ JOB ERROR:", ex));
        } else if (jobExecution.getStatus() == BatchStatus.COMPLETED) {
            log.info("Sending email to admin");
            try {
                emailService.sendEmail("donald9do@gmail.com", "Batch Job Finished",
                        "\"<h1>FMS BATCH SEND</h1><p>Batch Finished with status complete.</p>\"");
            } catch (MessagingException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

