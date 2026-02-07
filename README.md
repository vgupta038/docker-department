docker logs <container-id>
enter into the mysql-container and perform following::
docker exec -it mysql-container mysql -u root -p
Password:root

CREATE DATABASE department_db;

GRANT ALL PRIVILEGES ON department_db.* TO 'vishal'@'%';
FLUSH PRIVILEGES;

SHOW DATABASES;
exit



start the container::
docker run --network emp-dept-net --name department-container -d -p 8081:8080 7f04038c9e02
