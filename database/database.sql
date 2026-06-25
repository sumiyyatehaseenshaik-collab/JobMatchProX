CREATE TABLE candidates (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    experience INT,
    skills VARCHAR(200)
);

INSERT INTO candidates (name, experience, skills) VALUES
('Alice Johnson', 5, 'Java, Spring Boot, SQL, Docker'),
('Bob Martinez', 3, 'Python, Django, React, MongoDB'),
('Carol Williams', 7, 'C++, Algorithms, Data Structures, Linux'),
('David Kim', 2, 'JavaScript, Node.js, Vue.js, REST API'),
('Emma Davis', 4, 'Java, Kotlin, Android, Firebase'),
('Frank Chen', 8, 'Scala, Spark, Kafka, Hadoop'),
('Grace Lee', 1, 'HTML, CSS, JavaScript, React'),
('Henry Brown', 6, 'Go, Kubernetes, Terraform, AWS');