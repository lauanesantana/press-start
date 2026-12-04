drop database if exists pressstart;
create database pressstart;


use pressstart;

create table tipo_usuario (
    id int not null,
    modulo_administrativo varchar(1) not null,
    modulo_ong varchar(1) not null,
    modulo_voluntario varchar(1) not null,
    primary key (id)
);

create table ong (
    id int not null,
    nome varchar(100) not null,
    cnpj varchar(18),
    telefone varchar(20),
    cidade varchar(100),
    primary key (id)
);

create table usuario (
    id int not null,
    nome varchar(50),
    senha varchar(128) not null,
    tipo_usuario_id int not null,
    nascimento date,
    logradouro varchar(100),
    numero varchar(100),
    bairro varchar(100),
    cidade varchar(100),
    estado varchar(50),
    uf varchar(2),
    cep varchar(10),
    ong_id int,
    primary key (id),
    foreign key (tipo_usuario_id) references tipo_usuario(id),
    foreign key (ong_id) references ong(id)
);

create table vaga (
    id int not null,
    ong_id int not null,
    titulo varchar(100) not null,
    descricao varchar(255),
    data date not null,
    quantidade int not null,
    primary key (id),
    foreign key (ong_id) references ong(id)
);


show tables;

insert into tipo_usuario values ( 1, 'S', 'N', 'N' );
insert into usuario (id, nome, senha, tipo_usuario_id) values
( 1, 'Admin', '90a3d5e5e8bd5fd4acfaf86b304fa4e4bb7172238a19df25737a71e9e260201fbc6a19a0eee10f84d1e9ab443ee9aaabd9d4a1b5d2bb4c1813767adfdb144250', 1 );

/* Vamos popular o banco, descomenta aqui para testar */ 
insert into ong values ( 1, 'Me adote', '12.345.678/0001-00', '(16) 3333-3333', 'Araraquara' );
insert into ong values ( 2, 'Bem da Madrugada', '13.131.131/0001-33', '(16) 3444-4444', 'Araraquara' );

select * from ong;

select * from usuario;