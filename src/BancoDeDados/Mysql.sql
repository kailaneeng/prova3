
CREATE DATABASE gerenciamento_projetos;

USE gerenciamento_projetos;

CREATE TABLE projeto (

    id INT AUTO_INCREMENT PRIMARY KEY,

    nome VARCHAR(100) NOT NULL,

    cliente VARCHAR(100) NOT NULL,

    prazo DATE NOT NULL

);


CREATE TABLE tarefa (

    id INT AUTO_INCREMENT PRIMARY KEY,

    titulo VARCHAR(100) NOT NULL,

    responsavel VARCHAR(100) NOT NULL,

    prioridade VARCHAR(20) NOT NULL,

    projeto_id INT NOT NULL,

    CONSTRAINT fk_projeto
        FOREIGN KEY (projeto_id)
        REFERENCES projeto(id)

);