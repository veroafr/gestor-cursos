
USE devweb2;
SET FOREIGN_KEY_CHECKS=0;
TRUNCATE TABLE curso;
TRUNCATE TABLE professor;
TRUNCATE TABLE categoria;
SET FOREIGN_KEY_CHECKS=1;

INSERT INTO categoria (id, nome) VALUES
(1, 'Programação'),
(2, 'Dados'),
(3, 'Design');

INSERT INTO professor (id, nome, email, imagem) VALUES
(1, 'Ana Souza', 'ana.souza@example.com', 'https://images.unsplash.com/photo-1544723795-3fb6469f5b39'),
(2, 'Carlos Lima', 'carlos.lima@example.com', 'https://images.unsplash.com/photo-1500648767791-00dcc994a43e'),
(3, 'Marina Alves', 'marina.alves@example.com', 'https://images.unsplash.com/photo-1527980965255-d3b416303d12');

INSERT INTO curso (id, nome, descricao, data_inicio, data_final, imagem, professor_id, categoria_id) VALUES
(1, 'Spring Boot para Iniciantes',
 'Construção de APIs REST com Spring Boot, JPA e validação. Projeto guiado do zero ao deploy.',
 '2025-10-10', '2025-11-10',
 'https://images.unsplash.com/photo-1518779578993-ec3579fee39f',
 1, 1),
(2, 'SQL e Modelagem de Dados',
 'Normalização, chaves, relacionamentos e consultas SQL práticas com MySQL.',
 '2025-10-05', '2025-11-05',
 'https://images.unsplash.com/photo-1555949963-ff9fe0c870eb',
 2, 2),
(3, 'UI Design Essencial',
 'Princípios de tipografia, cor, espaçamento e prototipação para interfaces web.',
 '2025-10-15', '2025-11-20',
 'https://images.unsplash.com/photo-1498050108023-c5249f4df085',
 3, 3);
