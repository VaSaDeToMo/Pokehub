CREATE TABLE audience_feedback(
    review_id INT PRIMARY KEY NOT NULL,
    nationality VARCHAR(60) NOT NULL,
    gender VARCHAR(20),
    age INT,
    match_enjoyment_rating INT CHECK (match_enjoyment_rating BETWEEN 1 and 5) NOT NULL,
    location_rating INT CHECK (location_rating BETWEEN 1 AND 5) NOT NULL,
    overall_rating INT CHECK (overall_rating BETWEEN 1 AND 5) NOT NULL,
    region_name VARCHAR(50) NOT NULL,
    event_code VARCHAR(50) NOT NULL,
    FOREIGN KEY (event_code) REFERENCES events(event_code)
);