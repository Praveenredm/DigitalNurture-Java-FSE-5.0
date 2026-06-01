CREATE TABLE Resources (
                           resource_id INT PRIMARY KEY AUTO_INCREMENT,
                           event_id INT,
                           resource_type ENUM('pdf', 'image', 'link'),
                           resource_url VARCHAR(255) NOT NULL,
                           uploaded_at DATETIME NOT NULL,

                           FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

use cognizant;

INSERT INTO Resources (event_id, resource_type, resource_url, uploaded_at) VALUES
(1, 'pdf', 'https://example.com/ai_notes.pdf', '2025-07-10 12:00:00'),
 (1, 'link', 'https://youtube.com/ai-session', '2025-07-10 13:00:00'),
 (2, 'pdf', 'https://example.com/dl_guide.pdf', '2025-06-15 14:00:00'),
(3, 'image', 'https://example.com/startup_banner.jpg', '2025-05-20 11:00:00'),
 (4, 'pdf', 'https://example.com/aws_workshop.pdf', '2025-08-05 14:00:00');

select*from Resources;