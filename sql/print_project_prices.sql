SELECT p.id AS project_id,
       SUM(w.salary * DATEDIFF('MONTH', p.start_date, p.finish_date)) AS price
FROM project p
JOIN project_worker pw ON pw.project_id = p.id
JOIN worker w ON w.id = pw.worker_id
GROUP BY p.id, p.start_date, p.finish_date
ORDER BY price DESC;
