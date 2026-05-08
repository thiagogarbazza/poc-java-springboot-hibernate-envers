docker compose --project-name poc-java-springboot-hibernate-envers --file compose.yml down --volumes --remove-orphans

docker compose --project-name poc-java-springboot-hibernate-envers --file compose.yml up --abort-on-container-failure
