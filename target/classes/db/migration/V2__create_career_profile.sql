CREATE TABLE career_profile (
    owner_id UUID PRIMARY KEY REFERENCES app_user(id) ON DELETE CASCADE,
    position VARCHAR(160) NOT NULL DEFAULT '',
    company VARCHAR(160) NOT NULL DEFAULT '',
    company_details VARCHAR(2000) NOT NULL DEFAULT '',
    current_ctc VARCHAR(100) NOT NULL DEFAULT '',
    expected_ctc VARCHAR(100) NOT NULL DEFAULT '',
    experience_years VARCHAR(80) NOT NULL DEFAULT '',
    experience_start_date DATE,
    experience_details JSONB NOT NULL DEFAULT '[]'::jsonb,
    current_location VARCHAR(160) NOT NULL DEFAULT '',
    expected_locations JSONB NOT NULL DEFAULT '[]'::jsonb
);
