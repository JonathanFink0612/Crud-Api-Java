-- ============================================================
-- Dados iniciais para testes em ambiente de desenvolvimento
-- ============================================================

-- Pessoas
INSERT INTO pessoas (nome, cpf, email, data_nascimento, criado_em, atualizado_em)
VALUES ('Maria Souza', '46476727877', 'maria.souza@email.com', '1985-03-22', NOW(), NOW());

INSERT INTO pessoas (nome, cpf, email, data_nascimento, criado_em, atualizado_em)
VALUES ('Carlos Ferreira', '94271564835', 'carlos.ferreira@email.com', '1978-11-10', NOW(), NOW());

-- Telefones
INSERT INTO pessoa_telefones (pessoa_id, telefone) VALUES (1, '(11) 91234-5678');
INSERT INTO pessoa_telefones (pessoa_id, telefone) VALUES (1, '(11) 3456-7890');
INSERT INTO pessoa_telefones (pessoa_id, telefone) VALUES (2, '(21) 98765-4321');

-- Endereços
INSERT INTO enderecos (logradouro, numero, complemento, bairro, cidade, estado, cep, principal, pessoa_id, criado_em, atualizado_em)
VALUES ('Rua das Flores', '123', 'Apto 42', 'Centro', 'São Paulo', 'SP', '01310100', TRUE, 1, NOW(), NOW());

INSERT INTO enderecos (logradouro, numero, complemento, bairro, cidade, estado, cep, principal, pessoa_id, criado_em, atualizado_em)
VALUES ('Avenida Brasil', '500', NULL, 'Copacabana', 'Rio de Janeiro', 'RJ', '22041011', TRUE, 2, NOW(), NOW());
