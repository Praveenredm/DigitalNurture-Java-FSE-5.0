SELECT user_id,event_id,COUNT(*) AS duplicates FROM Registrations GROUP BY user_id, event_id HAVING COUNT(*) > 1;

-- database name
use cognizant;