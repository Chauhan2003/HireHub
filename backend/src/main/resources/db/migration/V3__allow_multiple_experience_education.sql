-- One profile can have many experience and education rows (not one-to-one).
ALTER TABLE candidate_experience DROP CONSTRAINT IF EXISTS uk_candidate_experience_profile_id;

ALTER TABLE candidate_education DROP CONSTRAINT IF EXISTS uk_candidate_education_profile_id;

CREATE INDEX IF NOT EXISTS idx_candidate_experience_profile_id ON candidate_experience (candidate_profile_id);

CREATE INDEX IF NOT EXISTS idx_candidate_education_profile_id ON candidate_education (candidate_profile_id);