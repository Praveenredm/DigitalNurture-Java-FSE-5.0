CREATE TABLE Events (
                        event_id INT PRIMARY KEY AUTO_INCREMENT,
                        title VARCHAR(200) NOT NULL,
                        description TEXT,
                        city VARCHAR(100) NOT NULL,
                        start_date DATETIME NOT NULL,
                        end_date DATETIME NOT NULL,
                        status ENUM('upcoming', 'completed', 'cancelled'),
                        organizer_id INT,

                        FOREIGN KEY (organizer_id) REFERENCES Users(user_id)
);
use cognizant;
INSERT INTO Events (title, description, city, start_date, end_date, status, organizer_id) VALUES
 ('Tech Conference 2025', 'Annual tech meetup', 'Bangalore', '2025-07-10 09:00:00', '2025-07-10 18:00:00', 'upcoming', 1),
('AI Summit', 'AI and ML discussions', 'Delhi', '2025-06-15 10:00:00', '2025-06-15 17:00:00', 'upcoming', 2),
  ('Startup Expo', 'Startup networking event', 'Mumbai', '2025-05-20 09:00:00', '2025-05-20 16:00:00', 'completed', 4),
('Cloud Workshop', 'Hands-on cloud training', 'Hyderabad', '2025-08-05 11:00:00', '2025-08-05 15:00:00', 'upcoming', 3);

select*from Events;