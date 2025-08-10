INSERT INTO tb_people(name, age) VALUES('Henrique', 12);
INSERT INTO tb_people(name, age) VALUES('Igor', 11);
INSERT INTO tb_people(name, age) VALUES('Max', 17);
INSERT INTO tb_people(name, age) VALUES('Alicia', 22);
INSERT INTO tb_people(name, age) VALUES('Ana Paula', 35);
INSERT INTO tb_people(name, age) VALUES('Mirian', 47);
INSERT INTO tb_people(name, age) VALUES('Frederico', 18);

INSERT INTO tb_user(username, password) VALUES('adm', '$2a$12$FKeur0LKBG2xS13KC2kzp.WAX23/TPWF7eUGBdKv1FOHAcqZeEtva');

INSERT INTO tb_role(authority, user_id) VALUES('ROLE_ADMIN', 1);
INSERT INTO tb_role(authority, user_id) VALUES('ROLE_OPERATOR', 1);
