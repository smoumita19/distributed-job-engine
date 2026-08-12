package com.moumita.jobengine.entity;

public enum JobStatus {
    SCHEDULED,
    QUEUED,
    RUNNING,
    RETRY_WAIT,
    SUCCESS,
    FAILED,
    CANCELLED
}
