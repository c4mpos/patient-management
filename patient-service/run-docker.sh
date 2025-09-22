#!/bin/bash
set -e

docker run --rm \
  --name patient-service \
  -p 4000:4000 \
  -p 5005:5005 \
  --network postgres_default \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://patient-service-db:5432/db \
  -e SPRING_DATASOURCE_USERNAME=admin_user \
  -e SPRING_DATASOURCE_PASSWORD=password \
  -e SPRING_JPA_HIBERNATE_DDL_AUTO=update \
  -e SPRING_SQL_INIT_MODE=always \
  patient-service
