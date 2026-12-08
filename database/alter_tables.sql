USE faculty_erp;
ALTER TABLE employees ADD FOREIGN KEY(department) REFERENCES departments(department_id);
ALTER TABLE faculty_course_schedule ADD FOREIGN KEY(assignment_id) REFERENCES faculty_courses(id);
ALTER TABLE faculty_courses ADD FOREIGN KEY(faculty) REFERENCES employees(employee_id), ADD FOREIGN KEY(course_id) REFERENCES courses(course_id);
