CREATE TABLE Students(
     student_id SERIAL PRIMARY KEY,
     student_name VARCHAR(250) NOT NULL,
     student_email VARCHAR(250) NOT NULL,
     student_phone VARCHAR(250) NOT NULL
);

CREATE TABLE Instructors(
    instructor_id SERIAL PRIMARY KEY,
    instructor_name VARCHAR(250) NOT NULL,
    instructor_email VARCHAR(250) NOT NULL
);

CREATE TABLE Courses(
    course_id SERIAL PRIMARY KEY,
    course_name VARCHAR(250) NOT NULL,
    description VARCHAR(250) NOT NULL,
    instructor_id INT NOT NULL,
    CONSTRAINT fk_instructor FOREIGN KEY (instructor_id) REFERENCES Instructors (instructor_id) ON DELETE CASCADE ON UPDATE CASCADE

);

CREATE TABLE StudentsCourse(
    student_id INTEGER,
    course_id INTEGER,
    PRIMARY KEY(student_id, course_id),
    CONSTRAINT fk_course FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE

);