drop database if exists gymdb;
create database gymdb;
use gymdb;

create table instructor(
    instructor_id smallint primary key auto_increment,
    name varchar(255),
    phone varchar(15) unique
);

create table workout_class(
    id smallint primary key auto_increment,
    name varchar(255),
    weekday enum('MONDAY','TUESDAY','WEDNESDAY','THURSDAY','FRIDAY','SATURDAY','SUNDAY'),
    start_time time not null ,
    max_spots smallint check(max_spots>0 & max_spots<50),
    instructor_id smallint,
    foreign key (instructor_id) references instructor(instructor_id)




)
