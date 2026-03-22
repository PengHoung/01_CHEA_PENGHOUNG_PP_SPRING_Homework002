INSERT INTO Students (student_name, student_email, student_phone)
VALUES ('Raya', 'raya123@gmail.com', '0123456789'),
       ('Han', 'han123@gmail.com', '0123456789'),
       ('Ping', 'ping123@gmail.com', '0123456789'),
       ('Leak', 'leak123@gmail.com', '0123456789'),
       ('Mina', 'mina123@gmail.com', '0123456789');

INSERT INTO Instructors (instructor_name, instructor_email)
VALUES ('Prof. Mana', 'mana567@gmail.com'),
       ('Prof. Susan', 'susan567@gmail.com'),
       ('Prof. Janya', 'janya567@gmail.com'),
       ('Prof. Limna', 'limna567@gmail.com'),
       ('Prof. Hana', 'hana567@gmail.com');

INSERT INTO Courses (course_name, description, instructor_id)
VALUES ('History', 'Learn about our history', 1),
       ('History', 'Learn about our history', 2),
       ('Chemistry', 'Learn about chemicals', 3),
       ('Math', 'Learn about calculations', 4),
       ('Biology', 'Learn about our technical systems', 5);

INSERT INTO StudentsCourse (student_id, course_id)
VALUES
    (2, 3),(3, 5),(4, 6),(6, 7),
    (4, 3),(5, 5),(2, 6),(2, 7),
    (5, 3),(4, 5),(6, 6),(3, 7);

