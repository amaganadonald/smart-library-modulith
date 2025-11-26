package com.amagana.smartLibrary.books.infrastructure.batch;

import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class StepLoggingListener implements StepExecutionListener {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(StepLoggingListener.class);

    @Override
    public void beforeStep(StepExecution stepExecution) {
        log.info("➡️  Step {} starting", stepExecution.getStepName());
    }

    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {
        log.info("⬅️  Step {} finished with status: {}",
                stepExecution.getStepName(),
                stepExecution.getStatus());

        if (stepExecution.getStatus() == BatchStatus.FAILED) {
            stepExecution.getFailureExceptions()
                    .forEach(ex -> log.error("❌ STEP ERROR:", ex));
        }

        return stepExecution.getExitStatus();
    }
}

