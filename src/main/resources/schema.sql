CREATE TABLE IF NOT EXISTS ARTICLE (
	post_id INT AUTO_INCREMENT PRIMARY KEY,
	title VARCHAR(255),
	content CLOB,
	author VARCHAR(255),
	publication_date TIMESTAMP,
	last_edited_date TIMESTAMP
);