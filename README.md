para criar o docker

docker compose -f docker/docker-compose.yml up -d

client pra iteragir com o bf

beekeeper

rode isso 
INSERT INTO tb_roles(role_id, name) 
VALUES (1, 'admin')
ON CONFLICT (role_id) DO NOTHING;

INSERT INTO tb_roles(role_id, name) 
VALUES (2, 'basic')
ON CONFLICT (role_id) DO NOTHING;