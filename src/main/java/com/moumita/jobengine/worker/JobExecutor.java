package com.moumita.jobengine.worker;

import com.moumita.jobengine.worker.JobExecutionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;

import java.util.UUID;

@Component
public class JobExecutor {

    private final ExecutorService executorService;
    private final JobExecutionService jobExecutionService;

    public JobExecutor(
            @Qualifier("jobExecutor") ExecutorService executorService,
            JobExecutionService jobExecutorService
    ) {
        this.executorService = executorService;
        this.jobExecutionService = jobExecutorService;
    }

    public void submit(UUID jobId) {
        executorService.submit(() ->
                jobExecutionService.execute(jobId));
    }
}
