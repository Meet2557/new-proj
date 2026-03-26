CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    nationality VARCHAR(50),
    date_of_birth DATE,
    passport_number VARCHAR(50),
    passport_expiry DATE,
    role VARCHAR(30) DEFAULT 'PASSENGER',
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE refresh_tokens (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    token TEXT NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE airports (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    iata_code CHAR(3) UNIQUE NOT NULL,
    icao_code CHAR(4) UNIQUE,
    name VARCHAR(200) NOT NULL,
    city VARCHAR(100) NOT NULL,
    country VARCHAR(100) NOT NULL,
    country_code CHAR(2),
    timezone VARCHAR(50),
    latitude DECIMAL(10,7),
    longitude DECIMAL(10,7),
    terminal_count INT DEFAULT 1,
    is_hub BOOLEAN DEFAULT FALSE
);
CREATE TABLE routes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    origin_airport_id UUID REFERENCES airports(id),
    destination_airport_id UUID REFERENCES airports(id),
    distance_km INT,
    estimated_duration_minutes INT,
    is_active BOOLEAN DEFAULT TRUE,
    UNIQUE(origin_airport_id, destination_airport_id)
);
CREATE TABLE aircraft_types (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    model VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100),
    total_seats INT NOT NULL,
    business_seats INT DEFAULT 0,
    premium_economy_seats INT DEFAULT 0,
    economy_seats INT DEFAULT 0,
    max_range_km INT,
    cruise_speed_kmh INT,
    cargo_capacity_kg INT
);
CREATE TABLE aircraft (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    registration_number VARCHAR(20) UNIQUE NOT NULL,
    aircraft_type_id UUID REFERENCES aircraft_types(id),
    airline VARCHAR(20) NOT NULL,
    manufacture_year INT,
    last_maintenance_date DATE,
    next_maintenance_date DATE,
    status VARCHAR(30) DEFAULT 'ACTIVE',
    total_flight_hours INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE flights (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    flight_number VARCHAR(10) NOT NULL,
    airline VARCHAR(20) NOT NULL,
    aircraft_id UUID REFERENCES aircraft(id),
    route_id UUID REFERENCES routes(id),
    departure_datetime TIMESTAMP NOT NULL,
    arrival_datetime TIMESTAMP NOT NULL,
    actual_departure TIMESTAMP,
    actual_arrival TIMESTAMP,
    status VARCHAR(30) DEFAULT 'SCHEDULED',
    gate VARCHAR(10),
    terminal VARCHAR(10),
    delay_minutes INT DEFAULT 0,
    delay_reason TEXT,
    available_business_seats INT,
    available_premium_seats INT,
    available_economy_seats INT,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE flight_prices (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    flight_id UUID REFERENCES flights(id) ON DELETE CASCADE,
    cabin_class VARCHAR(30) NOT NULL,
    base_price DECIMAL(10,2) NOT NULL,
    current_price DECIMAL(10,2) NOT NULL,
    currency CHAR(3) DEFAULT 'EUR',
    taxes DECIMAL(10,2) DEFAULT 0,
    updated_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE bookings (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    booking_reference VARCHAR(8) UNIQUE NOT NULL,
    user_id UUID REFERENCES users(id),
    booking_status VARCHAR(30) DEFAULT 'CONFIRMED',
    total_amount DECIMAL(12,2) NOT NULL,
    currency CHAR(3) DEFAULT 'EUR',
    payment_status VARCHAR(20) DEFAULT 'PENDING',
    booking_date TIMESTAMP DEFAULT NOW(),
    ticket_type VARCHAR(20) DEFAULT 'STANDARD',
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE booking_flights (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    booking_id UUID REFERENCES bookings(id) ON DELETE CASCADE,
    flight_id UUID REFERENCES flights(id),
    trip_type VARCHAR(20),
    sequence_number INT DEFAULT 1
);
CREATE TABLE passengers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    booking_id UUID REFERENCES bookings(id) ON DELETE CASCADE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE,
    passport_number VARCHAR(50),
    passport_expiry DATE,
    nationality VARCHAR(50),
    passenger_type VARCHAR(20) DEFAULT 'ADULT',
    frequent_flyer_number VARCHAR(20),
    meal_preference VARCHAR(30),
    special_assistance TEXT
);
CREATE TABLE seat_assignments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    passenger_id UUID REFERENCES passengers(id) ON DELETE CASCADE,
    flight_id UUID REFERENCES flights(id),
    seat_number VARCHAR(5) NOT NULL,
    cabin_class VARCHAR(30) NOT NULL,
    seat_type VARCHAR(20),
    is_extra_legroom BOOLEAN DEFAULT FALSE,
    price_paid DECIMAL(8,2) DEFAULT 0,
    assigned_at TIMESTAMP DEFAULT NOW(),
    UNIQUE(flight_id, seat_number)
);
CREATE TABLE loyalty_accounts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    membership_number VARCHAR(20) UNIQUE NOT NULL,
    tier VARCHAR(20) DEFAULT 'EXPLORER',
    total_miles INT DEFAULT 0,
    available_miles INT DEFAULT 0,
    tier_qualifying_miles INT DEFAULT 0,
    tier_expiry_date DATE,
    enrollment_date DATE DEFAULT CURRENT_DATE,
    updated_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE miles_transactions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    loyalty_account_id UUID REFERENCES loyalty_accounts(id),
    booking_id UUID REFERENCES bookings(id),
    transaction_type VARCHAR(30) NOT NULL,
    miles INT NOT NULL,
    description TEXT,
    flight_number VARCHAR(10),
    transaction_date TIMESTAMP DEFAULT NOW()
);
CREATE TABLE crew_members (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    employee_id VARCHAR(20) UNIQUE NOT NULL,
    user_id UUID REFERENCES users(id),
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL,
    license_number VARCHAR(50),
    license_expiry DATE,
    base_airport_id UUID REFERENCES airports(id),
    airline VARCHAR(20),
    hire_date DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE flight_crew_assignments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    flight_id UUID REFERENCES flights(id) ON DELETE CASCADE,
    crew_member_id UUID REFERENCES crew_members(id),
    assignment_role VARCHAR(50) NOT NULL,
    assigned_at TIMESTAMP DEFAULT NOW(),
    UNIQUE(flight_id, crew_member_id)
);
CREATE TABLE cargo_shipments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tracking_number VARCHAR(20) UNIQUE NOT NULL,
    flight_id UUID REFERENCES flights(id),
    sender_name VARCHAR(200),
    sender_address TEXT,
    recipient_name VARCHAR(200),
    recipient_address TEXT,
    weight_kg DECIMAL(8,2),
    dimensions_cm VARCHAR(50),
    cargo_type VARCHAR(50),
    status VARCHAR(30) DEFAULT 'BOOKED',
    declared_value DECIMAL(12,2),
    insurance_amount DECIMAL(12,2),
    special_handling TEXT,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);
CREATE TABLE notifications (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    type VARCHAR(50) NOT NULL,
    title VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    related_booking_id UUID REFERENCES bookings(id),
    related_flight_id UUID REFERENCES flights(id),
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE INDEX idx_flights_departure ON flights(departure_datetime);
CREATE INDEX idx_bookings_user_id ON bookings(user_id);
CREATE INDEX idx_notifications_user_id ON notifications(user_id, is_read);
