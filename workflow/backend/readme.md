create user workflow_test with password '123456';            // 创建用户
create database workflow_test owner workflow_test;                 // 创建数据库
grant all privileges on database workflow_test to workflow_test;   // 授权