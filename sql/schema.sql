
CREATE DATABASE IF NOT EXISTS devweb2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE devweb2;

CREATE TABLE IF NOT EXISTS categoria (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS professor (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL,
  imagem VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS curso (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  data_inicio DATE NOT NULL,
  data_final DATE NOT NULL,
  imagem VARCHAR(500),
  professor_id BIGINT NOT NULL,
  categoria_id BIGINT NOT NULL,
  CONSTRAINT fk_curso_professor FOREIGN KEY (professor_id) REFERENCES professor(id),
  CONSTRAINT fk_curso_categoria FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);
