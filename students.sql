create database studentDb;
use studentDb;
create table student(id int primary key Auto_increment,first_name varchar(20),last_name varchar(20),age int, email varchar(20) unique,phone_no int,created_at timestamp default current_timestamp,updated_at timestamp default current_timestamp,active_yn int default 1);
insert into student(first_name,last_name,age,email,phone_no) values("ar","zoo",21,"arzoo@gmail.com",1234567891);
select * from student;
insert into student(first_name,last_name,age,email,phone_no) values("tis","tulsani",21,"tisha@gmail.com",1234567811);
insert into student(first_name,last_name,age,email,phone_no) values("eshika","sawlani",21,"eshika@gmail.com",1234567191);
insert into student(first_name,last_name,age,email,phone_no) values("khushi","bhatia",21,"khushi@gmail.com",1234517891);
ALTER TABLE student
ALTER COLUMN active_yn SET DEFAULT 1;
select id,email,first_name,last_name,phone_no,active_yn from student where active_yn=1 and id=4;
update student set active_yn = 1 where id=4;
show tables;
describe student;
select count(id) as count from student where email="v@gmail.com" and id<> 31;
ALTER TABLE student
ADD CONSTRAINT  UNIQUE (email);

DELETE FROM student
WHERE id > 4;

create database productDb;
use productDb;
create table product_inventory(id int primary key auto_increment, price Decimal(5,2),product_name varchar(20),product_description varchar(30),product_category varchar(20));
insert into product_inventory(product_name,price,product_description,product_category) values("Laptop",9999.0,"portable personal computer","Technology");
insert into product_inventory(product_name,price,product_description,product_category) values("T-shirt",999.0,"printed high quality","fashion");
insert into product_inventory(product_name,price,product_description,product_category) values("Chips",99.0,"Mexican chips","Food");
insert into product_inventory(product_name,price,product_description,product_category) values("Ear-pods",999.0,"small loudspeaker","Technology");

create database expenseTracker;
use expenseTracker;
create table User(user_id int primary key auto_increment,name varchar(50) not null,username varchar(60) not null,email varchar(60) not null unique,password varchar(60) not null, phone_no varchar(20) not null,created_at timestamp default current_timestamp,updated_at timestamp default current_timestamp on update current_timestamp,active_yn int default 1);
create table Category(category_id int primary key auto_increment,user_id int not null, name varchar(20) not null,description varchar(100)not null,icon_url varchar(300), type enum('income','expense') not null default 'expense',created_at timestamp default current_timestamp,updated_at timestamp default current_timestamp on update current_timestamp,active_yn int default 1, foreign key(user_id) references User(user_id) on delete cascade);
-- transaction type is incoming or expense(outgoing) ,transaction_type varchar(20) 
create table Transaction(transaction_id int primary key auto_increment, user_id int not null,amount decimal(10,2) not null,category_id int not null,transaction_date date not null,notes varchar(100),created_at timestamp default current_timestamp,updated_at timestamp default current_timestamp on update current_timestamp,active_yn int default 1, foreign key(user_id) references User(user_id) on delete cascade, foreign key(category_id) references Category(category_id) on delete set null);

insert into Users(name,username,email,password,phone_no) values("Arzoo","this.too.is.zoo","arzoo@gmail.com","arz","9175627282");
INSERT INTO Categories(user_id, name, description)
VALUES (1, 'Shopping', 'General shopping expenses');
INSERT INTO Transactions(user_id, amount, category_id, transaction_date, notes)
VALUES (1, 50.00, 1, CURRENT_DATE(), 'Weekly groceries');

ALTER TABLE User RENAME TO Users;
ALTER TABLE Category RENAME TO Categories;
ALTER TABLE Transaction RENAME TO Transactions;






