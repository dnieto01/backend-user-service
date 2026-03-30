create table users (
                       id bigint auto_increment primary key,
                       username varchar(255),
                       email varchar(255),
                       active boolean
);

INSERT INTO users (username, email, active) VALUES
                                                ('alice', 'alice@example.com', TRUE),
                                                ('bob', 'bob@example.com', TRUE),
                                                ('charlie', 'charlie@example.com', FALSE),
                                                ('diana', 'diana@example.com', TRUE);