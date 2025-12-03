
CREATE TABLE Users (
    user_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE Films (
    film_id SERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    duration_minutes INT NOT NULL
);

CREATE TABLE Halls (
    hall_id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    seats_count INT NOT NULL,
    film_id INT NOT NULL,
    FOREIGN KEY (film_id) REFERENCES Films(film_id)
);

CREATE TABLE Seats (
    seat_id SERIAL PRIMARY KEY,
    hall_id INT NOT NULL,
    seat_number INT NOT NULL,
    FOREIGN KEY (hall_id) REFERENCES Halls(hall_id),
    UNIQUE(hall_id, seat_number)
);

CREATE TABLE Tickets (
    ticket_id SERIAL PRIMARY KEY,
    user_id INT NOT NULL,
    hall_id INT NOT NULL,
    seat_id INT NOT NULL,
    film_id INT NOT NULL,
    purchased_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (hall_id) REFERENCES Halls(hall_id),
    FOREIGN KEY (seat_id) REFERENCES Seats(seat_id),
    FOREIGN KEY (film_id) REFERENCES Films(film_id),
    UNIQUE(seat_id)
);
