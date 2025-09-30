#!/bin/bash
set -e

docker run --rm \
  --name billing-service \
  -p 4001:4001 \
  -p 9001:9001 \
  -p 5005:5005 \
  --network postgres_default \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://billing-service-db:5432/db \
  -e SPRING_DATASOURCE_USERNAME=admin_user \
  -e SPRING_DATASOURCE_PASSWORD=password \
  -e SPRING_JPA_HIBERNATE_DDL_AUTO=update \
  -e SPRING_SQL_INIT_MODE=always \
  billing-service
