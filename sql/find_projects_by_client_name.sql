SELECT p.id AS project_id, c.name AS client_name, p.start_date, p.finish_date,
       DATEDIFF('MONTH', p.start_date, p.finish_date) AS month_count
FROM project p
JOIN client c ON c.id = p.client_id
WHERE LOWER(c.name) = LOWER(?)
ORDER BY p.start_date;
