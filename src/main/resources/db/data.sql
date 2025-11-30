-- Insert dummy data into department table
INSERT INTO department (name) VALUES
('Human Resources'),
('Engineering'),
('Marketing');

-- Insert dummy data into employee table
INSERT INTO employee (name, email, department_id) VALUES
('John Doe', 'john.doe@example.com', 2),
('Jane Smith', 'jane.smith@example.com', 1),
('Peter Jones', 'peter.jones@example.com', 2),
('Mary Johnson', 'mary.johnson@example.com', 3),
('David Williams', 'david.williams@example.com', 2);
