create table events (
    event_code int not null primary key,
    event_name varchar(60) not null,
    region_name varchar(60) not null,
    event_year year not null,
    status enum('Finished', 'Ongoing', 'Discontinued')
);