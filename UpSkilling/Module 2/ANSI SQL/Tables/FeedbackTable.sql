CREATE TABLE Feedback (
                          feedback_id INT PRIMARY KEY AUTO_INCREMENT,
                          user_id INT,
                          event_id INT,
                          rating INT CHECK (rating BETWEEN 1 AND 5),
                          comments TEXT,
                          feedback_date DATE NOT NULL,

                          FOREIGN KEY (user_id) REFERENCES Users(user_id),
                          FOREIGN KEY (event_id) REFERENCES Events(event_id)
);
use cognizant;

INSERT INTO Feedback (user_id, event_id, rating, comments, feedback_date) VALUES
(1, 3, 5, 'Excellent event!', '2025-05-21'),
(2, 3, 4, 'Very informative', '2025-05-21'),
(3, 2, 5, 'Loved the AI sessions', '2025-06-16'),
(4, 3, 3, 'Could be better organized', '2025-05-21'),
 (5, 4, 4, 'Great workshop', '2025-08-06');

select* from Feedback;