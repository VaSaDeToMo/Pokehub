alter table events
    modify status enum('Finished', 'Ongoing', 'Discontinued') not null;