delete from authorities; 
delete from users; 

insert or ignore into users(username, password, enabled)
values('test@test.com','$2a$14$v0DlAN7spDkGS2C97HaXHuUklx5ltrdlT6LgBRd6KxRW1P2uBlTfC',true);

insert into authorities (username, authority)
values ('test@test.com', 'ROLE_ADMIN');


insert or ignore into users(username, password, enabled)
values('user@user.com','$2a$14$v0DlAN7spDkGS2C97HaXHuUklx5ltrdlT6LgBRd6KxRW1P2uBlTfC',true);

insert into authorities (username, authority)
values ('user@user.com', 'ROLE_USER');
