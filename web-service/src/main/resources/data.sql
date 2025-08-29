-- Insert RoomDetail data
INSERT INTO room_detail (room_type, amenities) VALUES
('Standard', 'Wi-Fi, TV'),
('Deluxe', 'Wi-Fi, TV, Air Conditioning'),
('Suite', 'Wi-Fi, TV, Jacuzzi');

-- Insert Room data
INSERT INTO room (room_number, room_detail_id) VALUES
('101', 1),  -- Standard Room
('102', 2),  -- Deluxe Room
('103', 3);  -- Suite Room

-- Insert Customer data
INSERT INTO customer (name, email) VALUES
('John Doe', 'john.doe@example.com'),
('Jane Smith', 'jane.smith@example.com');

-- Insert Booking data
INSERT INTO booking (check_in_date, check_out_date, room_id, customer_id) VALUES
('2023-08-18T12:30:00', '2023-08-19T12:30:00', 1, 1),  -- John Doe booking Room 101
('2023-08-19T12:30:00', '2023-08-20T12:30:00', 2, 2),  -- Jane Smith booking Room 102
('2023-08-20T12:30:00', '2023-08-21T12:30:00', 3, 1);  -- John Doe booking Room 103
