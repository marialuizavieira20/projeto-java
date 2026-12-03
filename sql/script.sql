CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

CREATE TABLE IF NOT EXISTS livros (
                                      id              INT PRIMARY KEY AUTO_INCREMENT,
                                      tipo            VARCHAR(10)  NOT NULL,
    titulo          VARCHAR(150) NOT NULL,
    autor           VARCHAR(100) NOT NULL,
    ano_publicacao  INT          NOT NULL,
    subgenero       VARCHAR(50),
    nivel_tensao    INT,
    universo        VARCHAR(100),
    CONSTRAINT chk_tipo CHECK (tipo IN ('ROMANCE', 'SUSPENSE', 'FANTASIA')),
    CONSTRAINT chk_tensao CHECK (nivel_tensao BETWEEN 1 AND 5)
    );