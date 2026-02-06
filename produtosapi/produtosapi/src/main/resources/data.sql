create table produto (
  id VARCHAR(255) not null PRIMARY KEY,
  nome VARCHAR(50) not null,
  descricao VARCHAR(300),
  preco numeric(18,2)
);