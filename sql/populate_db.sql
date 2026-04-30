INSERT INTO worker (name, birthday, level, salary) VALUES
('Ivan Petrenko', '1995-03-12', 'Senior', 6500),
('Olena Shevchenko', '1998-07-21', 'Middle', 3700),
('Maksym Kovalenko', '2001-01-05', 'Junior', 1500),
('Anna Bondarenko', '1992-11-30', 'Senior', 7200),
('Dmytro Melnyk', '2003-09-09', 'Trainee', 700),
('Sofia Tkachenko', '1999-02-18', 'Middle', 4100),
('Artem Klymenko', '1988-06-14', 'Senior', 9000),
('Kateryna Savchuk', '2002-12-03', 'Junior', 1800),
('Andrii Polishchuk', '1996-04-25', 'Middle', 3900),
('Nazar Moroz', '2004-05-11', 'Trainee', 800);

INSERT INTO client (name) VALUES
('TechNova'),
('SoftLine'),
('AgroPlus'),
('FinBridge'),
('EduSmart');

INSERT INTO project (client_id, start_date, finish_date) VALUES
(1, '2021-01-10', '2021-08-10'),
(1, '2022-02-01', '2022-12-01'),
(1, '2023-01-01', '2023-04-01'),
(2, '2020-03-15', '2021-06-15'),
(2, '2022-05-01', '2022-09-01'),
(3, '2019-01-01', '2020-12-31'),
(3, '2021-07-01', '2022-07-01'),
(4, '2022-09-10', '2023-09-10'),
(4, '2023-10-01', '2024-01-15'),
(5, '2021-11-01', '2022-02-01'),
(5, '2022-04-01', '2023-04-01');

INSERT INTO project_worker (project_id, worker_id) VALUES
(1, 1), (1, 2), (1, 3),
(2, 1), (2, 4), (2, 6), (2, 7),
(3, 2), (3, 8),
(4, 4), (4, 7), (4, 9),
(5, 3), (5, 5), (5, 8),
(6, 1), (6, 4), (6, 7), (6, 9),
(7, 2), (7, 6), (7, 9),
(8, 4), (8, 7), (8, 10),
(9, 5), (9, 8), (9, 10),
(10, 3), (10, 5),
(11, 1), (11, 2), (11, 6), (11, 9);
