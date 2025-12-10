-- Create the cvs table
CREATE TABLE IF NOT EXISTS cvs (
    email VARCHAR(320) NOT NULL,
    original_filename VARCHAR(255),
    uploaded_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    last_scanned_at DATETIME(6),
    cv_text_content MEDIUMTEXT NOT NULL,
    extracted_candidate_name VARCHAR(255),
    extracted_phone_number VARCHAR(64),
    last_scan_id BIGINT(20) UNSIGNED,
    PRIMARY KEY (email),
    INDEX (last_scanned_at),
    INDEX (last_scan_id)
) ENGINE=InnoDB;

-- Create the cv_scans table
CREATE TABLE IF NOT EXISTS cv_scans (
    scan_id BIGINT(20) UNSIGNED NOT NULL AUTO_INCREMENT,
    cv_email VARCHAR(320),
    processed_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    extracted_candidate_email VARCHAR(320) NOT NULL,
    extracted_candidate_name VARCHAR(255),
    extracted_phone_number VARCHAR(64),
    matched_keyword_count INT(10) UNSIGNED NOT NULL DEFAULT 0,
    total_active_keyword_count INT(10) UNSIGNED NOT NULL DEFAULT 0,
    match_score DECIMAL(6, 5) NOT NULL DEFAULT 0.00000,
    text_content MEDIUMTEXT,
    PRIMARY KEY (scan_id),
    INDEX (cv_email),
    FOREIGN KEY (cv_email) REFERENCES cvs(email)
) ENGINE=InnoDB;

-- Create the cv_scan_matches table
CREATE TABLE IF NOT EXISTS cv_scan_matches (
    scan_match_id BIGINT(20) UNSIGNED NOT NULL AUTO_INCREMENT,
    scan_id BIGINT(20) UNSIGNED NOT NULL,
    keyword_id BIGINT(20) NOT NULL,
    occurrence_count INT(10) UNSIGNED NOT NULL,
    PRIMARY KEY (scan_match_id),
    INDEX (scan_id),
    INDEX (keyword_id),
    FOREIGN KEY (scan_id) REFERENCES cv_scans(scan_id)
) ENGINE=InnoDB;

-- Create the keywords table
CREATE TABLE IF NOT EXISTS keywords (
    keyword_id BIGINT(20) NOT NULL AUTO_INCREMENT,
    keyword_phrase VARCHAR(255) NOT NULL,
    keyword_phrase_lower VARCHAR(255),
    keyword_is_active TINYINT(1) NOT NULL DEFAULT 1,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    version INT(11) NOT NULL DEFAULT 0,
    PRIMARY KEY (keyword_id),
    UNIQUE KEY (keyword_phrase_lower),
    INDEX (keyword_is_active),
    INDEX (updated_at)
) ENGINE=InnoDB;

-- Create a generated column for keyword_phrase_lower
ALTER TABLE keywords ADD COLUMN IF NOT EXISTS keyword_phrase_lower VARCHAR(255)
    GENERATED ALWAYS AS (LOWER(keyword_phrase)) STORED;
