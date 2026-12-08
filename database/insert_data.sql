USE faculty_erp;
INSERT INTO departments(name,capacity) VALUES ('Computer Science',50),('Mathematics',30);
INSERT INTO courses(course_code,name,year,term,credits,capacity) VALUES ('CS101','DSA',2026,1,4,60),('CS102','ML',2026,1,4,60),('CS103','OS',2026,1,4,60),('CS104','DBMS',2026,1,4,60),('CS105','CN',2026,1,4,60);
-- Replace both addresses before running.
INSERT INTO users(email,role) VALUES ('admin@example.com','ADMIN'),('user@example.com','USER');
