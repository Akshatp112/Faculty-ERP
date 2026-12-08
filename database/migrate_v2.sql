USE faculty_erp;
-- Back up first. Run once. Existing global schedules are copied to existing assignments.
ALTER TABLE departments ADD UNIQUE(name);
CREATE TABLE faculty_course_schedule(id BIGINT AUTO_INCREMENT PRIMARY KEY,assignment_id BIGINT NOT NULL,day VARCHAR(15) NOT NULL,start_time TIME NOT NULL,end_time TIME NOT NULL,CHECK(start_time < end_time),FOREIGN KEY(assignment_id) REFERENCES faculty_courses(id));
INSERT INTO faculty_course_schedule(assignment_id,day,start_time,end_time) SELECT f.id,s.day,s.start_time,s.end_time FROM faculty_courses f JOIN course_schedule s ON s.course_id=f.course_id;
