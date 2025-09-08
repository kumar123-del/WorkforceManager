TRUNCATE TABLE employees RESTART IDENTITY CASCADE;

INSERT INTO employees (emp_code, name, email, role, department, location, salary)
VALUES
('EMP001', 'Rama Krishna', 'ramakrishna@wipro.com', 'Developer', 'IT', 'Hyderabad', 55000),
('EMP002', 'Anusha Reddy', 'anusha@wipro.com', 'Tester', 'QA', 'Bangalore', 48000),
('EMP003', 'Vikram Singh', 'vikram@wipro.com', 'Manager', 'HR', 'Chennai', 75000),
('EMP004', 'Sita Devi', 'sita@wipro.com', 'Analyst', 'Finance', 'Pune', 60000),
('EMP005', 'Arjun Mehta', 'arjun@wipro.com', 'Developer', 'IT', 'Delhi', 52000),
('EMP006', 'Priya Sharma', 'priya@wipro.com', 'Designer', 'UI/UX', 'Hyderabad', 47000),
('EMP007', 'Kiran Kumar', 'kiran@wipro.com', 'Lead', 'IT', 'Chennai', 82000),
('EMP008', 'Meena Joshi', 'meena@wipro.com', 'HR Executive', 'HR', 'Bangalore', 45000),
('EMP009', 'Rajesh Patel', 'rajesh@wipro.com', 'Consultant', 'Business', 'Pune', 68000),
('EMP010', 'Swathi Rao', 'swathi@wipro.com', 'Intern', 'IT', 'Hyderabad', 25000);
