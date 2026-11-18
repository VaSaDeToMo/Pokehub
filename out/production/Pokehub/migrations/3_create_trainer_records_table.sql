CREATE TABLE trainer_records (
	trainer_license int PRIMARY KEY NOT NULL,
    event_code VARCHAR(50) NOT NULL,
    trainer_name VARCHAR(100) NOT NULL,
    wins INT default 0,
    losses INT default 0,
    registration_year INT,
    FOREIGN KEY (event_code) REFERENCES events(event_code)
);