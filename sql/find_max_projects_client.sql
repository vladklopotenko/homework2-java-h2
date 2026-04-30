SELECT c.name, COUNT(p.id) AS project_count
FROM client c
JOIN project p ON p.client_id = c.id
GROUP BY c.id, c.name
HAVING COUNT(p.id) = (
    SELECT MAX(projects_amount)
    FROM (
        SELECT COUNT(id) AS projects_amount
        FROM project
        GROUP BY client_id
    )
)
ORDER BY c.name;
