-- Seed data: 3 departments, 5 Tamil-named staff per department (15 total),
-- and 10 Tamil-named students per department (30 total).

INSERT INTO department (department_code, department_name) VALUES
    ('CS', 'Computer Science'),
    ('MATH', 'Maths'),
    ('CHEM', 'Chemistry');

-- Computer Science Staff (5)
INSERT INTO staff (staff_code, first_name, last_name, designation, email, department_id) VALUES
    ('STFCS01', 'Subramanian', 'Natarajan', 'Professor', 'subramanian.n@college.edu', (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('STFCS02', 'Meenakshi', 'Sundaram', 'Associate Professor', 'meenakshi.s@college.edu', (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('STFCS03', 'Thirumalai', 'Murugan', 'Assistant Professor', 'thirumalai.m@college.edu', (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('STFCS04', 'Kanimozhi', 'Selvam', 'Assistant Professor', 'kanimozhi.s@college.edu', (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('STFCS05', 'Arivazhagan', 'Palanisamy', 'Lecturer', 'arivazhagan.p@college.edu', (SELECT department_id FROM department WHERE department_code = 'CS'));

-- Maths Staff (5)
INSERT INTO staff (staff_code, first_name, last_name, designation, email, department_id) VALUES
    ('STFMA01', 'Ramanujan', 'Krishnamurthy', 'Professor', 'ramanujan.k@college.edu', (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('STFMA02', 'Lakshmi', 'Narayanan', 'Associate Professor', 'lakshmi.n@college.edu', (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('STFMA03', 'Senthilkumar', 'Vairavan', 'Assistant Professor', 'senthilkumar.v@college.edu', (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('STFMA04', 'Karpagam', 'Shanmugam', 'Assistant Professor', 'karpagam.s@college.edu', (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('STFMA05', 'Elangovan', 'Thangavel', 'Lecturer', 'elangovan.t@college.edu', (SELECT department_id FROM department WHERE department_code = 'MATH'));

-- Chemistry Staff (5)
INSERT INTO staff (staff_code, first_name, last_name, designation, email, department_id) VALUES
    ('STFCH01', 'Sivakumar', 'Venkatesan', 'Professor', 'sivakumar.v@college.edu', (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('STFCH02', 'Bhuvaneshwari', 'Ramasamy', 'Associate Professor', 'bhuvaneshwari.r@college.edu', (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('STFCH03', 'Pugazhendhi', 'Manickam', 'Assistant Professor', 'pugazhendhi.m@college.edu', (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('STFCH04', 'Maragatham', 'Govindaraj', 'Assistant Professor', 'maragatham.g@college.edu', (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('STFCH05', 'Nallathambi', 'Chinnasamy', 'Lecturer', 'nallathambi.c@college.edu', (SELECT department_id FROM department WHERE department_code = 'CHEM'));

-- Computer Science Students (10)
INSERT INTO students (roll_number, first_name, last_name, email, enrollment_year, department_id) VALUES
    ('CS2026001', 'Aravindhan', 'Baskaran', 'aravindhan.b@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026002', 'Tamilarasi', 'Kumaran', 'tamilarasi.k@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026003', 'Karthikeyan', 'Rajan', 'karthikeyan.r@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026004', 'Kayalvizhi', 'Sankar', 'kayalvizhi.s@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026005', 'Vigneshwaran', 'Mohan', 'vigneshwaran.m@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026006', 'Ilakiya', 'Sekar', 'ilakiya.s@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026007', 'Praveenkumar', 'Anand', 'praveenkumar.a@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026008', 'Nithya', 'Balaji', 'nithya.b@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026009', 'Dinesh', 'Pandian', 'dinesh.p@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS')),
    ('CS2026010', 'Abirami', 'Velmurugan', 'abirami.v@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CS'));

-- Maths Students (10)
INSERT INTO students (roll_number, first_name, last_name, email, enrollment_year, department_id) VALUES
    ('MA2026001', 'Iniyan', 'Kandasamy', 'iniyan.k@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026002', 'Mathivadhani', 'Suresh', 'mathivadhani.s@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026003', 'Gokulakrishnan', 'Perumal', 'gokulakrishnan.p@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026004', 'Yazhini', 'Arumugam', 'yazhini.a@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026005', 'Saravanan', 'Devaraj', 'saravanan.d@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026006', 'Aishwarya', 'Kannan', 'aishwarya.k@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026007', 'Muthukumar', 'Rathinam', 'muthukumar.r@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026008', 'Deepika', 'Srinivasan', 'deepika.s@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026009', 'Harish', 'Chellappan', 'harish.c@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH')),
    ('MA2026010', 'Vennila', 'Marimuthu', 'vennila.m@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'MATH'));

-- Chemistry Students (10)
INSERT INTO students (roll_number, first_name, last_name, email, enrollment_year, department_id) VALUES
    ('CH2026001', 'Kathiravan', 'Veerappan', 'kathiravan.v@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026002', 'Mullai', 'Nagarajan', 'mullai.n@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026003', 'Prakash', 'Sivalingam', 'prakash.s@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026004', 'Thenmozhi', 'Rajendran', 'thenmozhi.r@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026005', 'Bharath', 'Ponnusamy', 'bharath.p@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026006', 'Kavitha', 'Lakshmanan', 'kavitha.l@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026007', 'Surya', 'Balasubramanian', 'surya.b@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026008', 'Pavithra', 'Ganesan', 'pavithra.g@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026009', 'Manikandan', 'Duraisamy', 'manikandan.d@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM')),
    ('CH2026010', 'Janani', 'Karunanidhi', 'janani.k@student.college.edu', 2026, (SELECT department_id FROM department WHERE department_code = 'CHEM'));
