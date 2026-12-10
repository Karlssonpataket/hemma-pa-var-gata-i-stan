# Inlämningsuppgift 3 utveckling mot databaser
### 1.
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

);

### 2.
insert into instructor (name,phone) values
('Jonatan Svensson','0707112233'),
('Mia Jansson', '0707122334');


insert into workout_class (name, weekday, start_time, max_spots, instructor_id) values
('svettas till döds', 'TUESDAY','09:30:00',30,1),
('Cross Fit extreme','TUESDAY','06:00:00',49,1),
('Hoppgympa', 'WEDNESDAY','19:00:00',40,1),
('Strykepass','Thursday','18:30:00',20,1);

### 3.
select * from workout_class where weekday='TUESDAY' ORDER BY start_time;

2,Cross Fit extreme,TUESDAY,06:00:00,49,1
1,svettas till döds,TUESDAY,09:30:00,30,1


select workout_class.id,workout_class.name,workout_class.weekday,workout_class.start_time, instructor.name
from workout_class join instructor where instructor.instructor_id = workout_class.instructor_id;

1,svettas till döds,TUESDAY,09:30:00,Jonatan Svensson
2,Cross Fit extreme,TUESDAY,06:00:00,Jonatan Svensson
3,Hoppgympa,WEDNESDAY,19:00:00,Jonatan Svensson
4,Strykepass,THURSDAY,18:30:00,Jonatan Svensson
