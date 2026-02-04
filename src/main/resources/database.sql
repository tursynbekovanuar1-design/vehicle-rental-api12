CREATE TABLE vehicle (
                         id VARCHAR(10) PRIMARY KEY,
                         brand VARCHAR(50),
                         model VARCHAR(50),
                         price_per_day DOUBLE,
                         available BOOLEAN
);

CREATE TABLE client (
                        id VARCHAR(10) PRIMARY KEY,
                        name VARCHAR(100),
                        driver_license VARCHAR(50)
);
