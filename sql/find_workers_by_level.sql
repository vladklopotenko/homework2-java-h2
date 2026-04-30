SELECT name, birthday, level, salary
FROM worker
WHERE level = ?
ORDER BY salary DESC, name;
