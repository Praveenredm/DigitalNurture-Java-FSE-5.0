CREATE TABLE Sessions (
                          session_id INT PRIMARY KEY AUTO_INCREMENT,
                          event_id INT,
                          title VARCHAR(200) NOT NULL,
                          speaker_name VARCHAR(100) NOT NULL,
                          start_time DATETIME NOT NULL,
                          end_time DATETIME NOT NULL,

                          FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

use cognizant;

INSERT INTO Sessions (event_id, title, speaker_name, start_time, end_time) VALUES
(1, 'Future of AI', 'Dr. Rajesh', '2025-07-10 09:30:00', '2025-07-10 10:30:00'),
(1, 'Web Development Trends', 'Ankit Mehta', '2025-07-10 11:00:00', '2025-07-10 12:00:00'),
 (2, 'Deep Learning Basics', 'Priya Sharma', '2025-06-15 10:30:00', '2025-06-15 11:30:00'),
(2, 'NLP Advances', 'Karan Gupta', '2025-06-15 12:00:00', '2025-06-15 13:00:00'),
(3, 'Startup Funding', 'Vikas Jain', '2025-05-20 10:00:00', '2025-05-20 11:00:00'),
(4, 'AWS Hands-on', 'Suresh Kumar', '2025-08-05 11:30:00', '2025-08-05 13:00:00');

select*from Sessions;