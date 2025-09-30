#!/bin/bash
set -e

# Stop and remove the container if running
if [ "$(docker ps -q -f name=patient-service)" ]; then
  docker stop patient-service
fi
