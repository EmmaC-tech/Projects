-- Insert categories
INSERT INTO category (category_name) VALUES ('Woodworking');
INSERT INTO category (category_name) VALUES ('Home Improvement');
INSERT INTO category (category_name) VALUES ('DIY');
INSERT INTO category (category_name) VALUES ('Automotive');
INSERT INTO category (category_name) VALUES ('Gardening');

-- Insert a sample project
INSERT INTO project (project_name, estimated_hours, actual_hours, difficulty, notes)
VALUES ('Build a Bookshelf', 10.00, 12.50, 3, 'Simple wooden bookshelf project.');

-- Insert materials for the project (project_id = 1)
INSERT INTO material (project_id, material_name, num_required, cost)
VALUES (1, '2x4 Lumber', 8, 4.50);

INSERT INTO material (project_id, material_name, num_required, cost)
VALUES (1, 'Wood Screws', 1, 6.99);

INSERT INTO material (project_id, material_name, num_required, cost)
VALUES (1, 'Wood Glue', 1, 3.49);

INSERT INTO material (project_id, material_name, num_required, cost)
VALUES (1, 'Sandpaper Pack', 1, 5.99);

-- Insert steps for the project (project_id = 1)
INSERT INTO step (project_id, step_order, step_text)
VALUES (1, 1, 'Cut all lumber pieces to the required lengths.');

INSERT INTO step (project_id, step_order, step_text)
VALUES (1, 2, 'Assemble the frame using wood screws and glue.');

INSERT INTO step (project_id, step_order, step_text)
VALUES (1, 3, 'Attach shelves evenly with screws.');

INSERT INTO step (project_id, step_order, step_text)
VALUES (1, 4, 'Sand all surfaces until smooth.');

INSERT INTO step (project_id, step_order, step_text)
VALUES (1, 5, 'Apply stain or paint as desired.');

-- Link project to categories
INSERT INTO project_category (project_id, category_id) VALUES (1, 1);
INSERT INTO project_category (project_id, category_id) VALUES (1, 3);
INSERT INTO project_category (project_id, category_id) VALUES (1, 2);
