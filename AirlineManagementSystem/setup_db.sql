CREATE DATABASE IF NOT EXISTS airlinemanagementsystem;
USE airlinemanagementsystem;

CREATE TABLE IF NOT EXISTS login(
    username varchar(20),
    password varchar(20)
);

-- Insert default admin user
INSERT INTO login VALUES('admin', 'admin');

CREATE TABLE IF NOT EXISTS passenger(
    name varchar(50),
    nationality varchar(50),
    phone varchar(15),
    address varchar(100),
    aadhar varchar(20),
    gender varchar(10)
);

CREATE TABLE IF NOT EXISTS flight(
    f_code varchar(20),
    f_name varchar(50),
    source varchar(50),
    destination varchar(50)
);

-- Insert dummy flights
INSERT INTO flight VALUES('F101', 'Air India', 'Delhi', 'Mumbai');
INSERT INTO flight VALUES('F102', 'IndiGo', 'Mumbai', 'Bangalore');
INSERT INTO flight VALUES('F103', 'SpiceJet', 'Delhi', 'Chennai');
INSERT INTO flight VALUES('F104', 'Vistara', 'Bangalore', 'Kolkata');

CREATE TABLE IF NOT EXISTS reservation(
    PNR varchar(20),
    TIC varchar(20),
    aadhar varchar(20),
    name varchar(50),
    nationality varchar(50),
    flightname varchar(50),
    flightcode varchar(20),
    src varchar(50),
    des varchar(50),
    ddate varchar(30)
);

CREATE TABLE IF NOT EXISTS cancel(
    pnr varchar(20),
    name varchar(50),
    cancelno varchar(20),
    fcode varchar(20),
    ddate varchar(30)
);
