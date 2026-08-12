

CREATE TABLE jobs (
    id UUID PRIMARY KEY,

    name VARCHAR(255) NOT NULL,
    job_type VARCHAR(100) NOT NULL,
    payload JSONB NOT NULL,
    status VARCHAR(50) NOT NULL,
        CHECK (status IN (
                'SCHEDULED',
                'QUEUED',
                'RUNNING',
                'RETRY_WAIT',
                'SUCCESS',
                'FAILED',
                'CANCELLED'
            )),

    scheduled_at TIMESTAMPTZ NOT NULL,
    next_run_at TIMESTAMPTZ NOT NULL,
    started_at TIMESTAMPTZ,
    completed_at TIMESTAMPTZ,

    retry_count INTEGER NOT NULL DEFAULT 0
        CHECK (retry_count >= 0),
    max_retries INTEGER NOT NULL DEFAULT 3
        CHECK (max_retries >= 0),
    execution_timeout_seconds INTEGER NOT NULL DEFAULT 300
        CHECK (execution_timeout_seconds > 0),

    claimed_by VARCHAR(255),
    claimed_at TIMESTAMPTZ,
    claim_expires_at TIMESTAMPTZ,

    last_error TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT  NOW()
);

CREATE INDEX idx_jobs_status_scheduled_at
ON jobs (status, scheduled_at);