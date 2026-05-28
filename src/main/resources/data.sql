-- 1. Primeiro inserimos as categorias na TB_CATEGORY
INSERT INTO tb_category (name) VALUES ('Eletrônicos');
INSERT INTO tb_category (name) VALUES ('Livros');
INSERT INTO tb_category (name) VALUES ('Jogos');

-- 2. Depois inserimos os produtos na TB_PRODUCT apontando para o ID das categorias acima
INSERT INTO tb_product (name, description, price, img_url, quantity, category_id) VALUES ('Smartphone Samsung Galaxy', 'Celular com 128GB de armazenamento e 8GB de RAM.', 2500.00, 'https://raw.githubusercontent.com/devsuperior/dscatalog-resources/master/images/1-big.jpg', 50, 1);

INSERT INTO tb_product (name, description, price, img_url, quantity, category_id) VALUES ('O Senhor dos Anéis', 'Edição completa em volume único.', 89.90, 'https://raw.githubusercontent.com/devsuperior/dscatalog-resources/master/images/2-big.jpg', 120, 2);

INSERT INTO tb_product (name, description, price, img_url, quantity, category_id) VALUES ('PlayStation 5', 'Console com controle DualSense e 825GB SSD.', 4200.00, 'https://raw.githubusercontent.com/devsuperior/dscatalog-resources/master/images/3-big.jpg', 15, 3);

INSERT INTO tb_product (name, description, price, img_url, quantity, category_id) VALUES ('Mouse Gamer RGB', 'Mouse óptico de alta precisão com 12000 DPI.', 150.00, 'https://raw.githubusercontent.com/devsuperior/dscatalog-resources/master/images/4-big.jpg', 200, 1);