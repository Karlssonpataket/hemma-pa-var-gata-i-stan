drop database if exists gymdb;
create database gymdb;
use gymdb;

create table instructor(
    id smallint primary key auto_increment,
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
    foreign key (instructor_id) references instructor(id)

);
insert ignore into instructor (name,phone) values
                    ('Jonatan Svensson','0707112233'),
                    ('Mia Jansson', '0707122334');

truncate table workout_class;
replace into workout_class (name, weekday, start_time, max_spots, instructor_id) values
    ('svettas till döds', 'TUESDAY','09:30:00',30,1),
    ('Cross Fit extreme','TUESDAY','06:00:00',49,1),
    ('Hoppgympa', 'WEDNESDAY','19:00:00',40,1),
    ('Styrkepass','Thursday','18:30:00',20,1);

select * from workout_class where weekday='TUESDAY' ORDER BY start_time;

select workout_class.id,workout_class.name,workout_class.weekday,workout_class.start_time, instructor.name
from workout_class join instructor where instructor.id = workout_class.instructor_id;

select instructor.name,count(instructor_id)from workout_class as antal_pass_per_instruktör
join instructor where instructor.id = instructor_id group by instructor.name;

select instructor.id, instructor.name from instructor left join workout_class ON instructor.id = workout_class.instructor_id
where workout_class.id is null;