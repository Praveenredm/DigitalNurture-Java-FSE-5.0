CREATE TABLE Registrations (
                               registration_id INT PRIMARY KEY AUTO_INCREMENT,
                               user_id INT,
                               event_id INT,
                               registration_date DATE NOT NULL,

                               FOREIGN KEY (user_id) REFERENCES Users(user_id),
                               FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

use cognizant;

INSERT INTO Registrations (user_id, event_id, registration_date) VALUES
 (1, 1, '2025-06-01'),
(2, 1, '2025-06-02'),
(3, 2, '2025-06-03'),
(4, 3, '2025-05-10'),
(5, 4, '2025-07-01'),
(1, 2, '2025-06-05');

select* from Registrations;
