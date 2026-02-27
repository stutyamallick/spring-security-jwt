INSERT INTO USERS (username, password, enabled)
    VALUES ('smam1', '$2a$12$/8l3c/HRvPb8/EvJay0xp.uGWRILBfUKUDlo0Yr2L.ndBzlI88Z6y', true);

INSERT INTO USERS (username, password, enabled)
    VALUES ('spayg', '$2a$12$/8l3c/HRvPb8/EvJay0xp.uGWRILBfUKUDlo0Yr2L.ndBzlI88Z6y', true);

INSERT INTO USERS (username, password, enabled)
    VALUES ('omkar', '$2a$12$/8l3c/HRvPb8/EvJay0xp.uGWRILBfUKUDlo0Yr2L.ndBzlI88Z6y', false);

INSERT INTO USERS (username, password, enabled)
    VALUES ('pawan', '$2a$12$/8l3c/HRvPb8/EvJay0xp.uGWRILBfUKUDlo0Yr2L.ndBzlI88Z6y', true);

INSERT INTO USERS (username, password, enabled)
    VALUES ('praveen', '$2a$12$/8l3c/HRvPb8/EvJay0xp.uGWRILBfUKUDlo0Yr2L.ndBzlI88Z6y', true);

INSERT INTO USERS (username, password, enabled)
    VALUES ('pratik', '$$2a$12$/8l3c/HRvPb8/EvJay0xp.uGWRILBfUKUDlo0Yr2L.ndBzlI88Z6y', true);

INSERT INTO AUTHORITIES (username, authority) VALUES ('smam1', 'ROLE_USER');
INSERT INTO AUTHORITIES (username, authority) VALUES ('spayg', 'ROLE_USER');
INSERT INTO AUTHORITIES (username, authority) VALUES ('omkar', 'USER');
INSERT INTO AUTHORITIES (username, authority) VALUES ('pawan', 'USER');
INSERT INTO AUTHORITIES (username, authority) VALUES ('praveen', 'ROLE_ADMIN');
INSERT INTO AUTHORITIES (username, authority) VALUES ('pratik', 'ROLE_ADMIN');