CREATE TABLE candidate_profile (
    id                       UUID         NOT NULL,
    user_id                  UUID         NOT NULL,
    headline                 VARCHAR(255),
    summary                  TEXT,
    phone                    VARCHAR(10),
    profile_image_url        VARCHAR(255),
    profile_image_public_id  VARCHAR(255),
    notice_period_days       INTEGER,
    country                  VARCHAR(255),
    state                    VARCHAR(255),
    city                     VARCHAR(255),
    postal_code              VARCHAR(255),
    address                  VARCHAR(500),
    resume_url               VARCHAR(255),
    resume_public_id         VARCHAR(255),
    linkedin_url             VARCHAR(255),
    github_url               VARCHAR(255),
    portfolio_url            VARCHAR(255),
    website_url              VARCHAR(255),
    created_at               TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at               TIMESTAMP,
    CONSTRAINT pk_candidate_profile PRIMARY KEY (id),
    CONSTRAINT uk_candidate_profile_user_id UNIQUE (user_id),
    CONSTRAINT fk_candidate_profile_user FOREIGN KEY (user_id) REFERENCES users (id)
);

CREATE TABLE candidate_experience (
    id                    UUID         NOT NULL,
    candidate_profile_id  UUID         NOT NULL,
    company_name          VARCHAR(255),
    job_title             VARCHAR(255),
    employment_type       VARCHAR(20),
    location              VARCHAR(255),
    start_date            DATE,
    end_date              DATE,
    currently_working     BOOLEAN,
    description           TEXT,
    created_at            TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMP,
    CONSTRAINT pk_candidate_experience PRIMARY KEY (id),
    CONSTRAINT uk_candidate_experience_profile_id UNIQUE (candidate_profile_id),
    CONSTRAINT fk_candidate_experience_profile FOREIGN KEY (candidate_profile_id) REFERENCES candidate_profile (id),
    CONSTRAINT ck_candidate_experience_employment_type CHECK (
        employment_type IS NULL OR employment_type IN ('FULL_TIME', 'PART_TIME', 'CONTRACT', 'INTERNSHIP')
    )
);

CREATE TABLE candidate_education (
    id                    UUID         NOT NULL,
    candidate_profile_id  UUID         NOT NULL,
    institution_name      VARCHAR(255),
    field_of_study        VARCHAR(255),
    start_year            INTEGER,
    end_year              INTEGER,
    score                 VARCHAR(255),
    description           TEXT,
    created_at            TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMP,
    CONSTRAINT pk_candidate_education PRIMARY KEY (id),
    CONSTRAINT uk_candidate_education_profile_id UNIQUE (candidate_profile_id),
    CONSTRAINT fk_candidate_education_profile FOREIGN KEY (candidate_profile_id) REFERENCES candidate_profile (id)
);