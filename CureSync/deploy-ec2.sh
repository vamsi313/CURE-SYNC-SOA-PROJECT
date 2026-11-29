#!/bin/bash
set -e

echo "=========================================================="
echo "   CureSync Microservices - Automated Cloud Deployment"
echo "=========================================================="

echo "[1/4] Installing Docker, Docker Compose, Headless Java 17, and Maven..."
sudo apt-get clean
sudo apt-get update -y
sudo apt-get install -y --no-install-recommends openjdk-17-jdk-headless maven docker.io docker-compose

echo "[2/4] Enabling Docker service..."
sudo systemctl enable --now docker
sudo usermod -aG docker $USER || true

echo "[3/4] Building microservice JARs..."
export MAVEN_OPTS="-Xmx1024m"
mvn clean package -DskipTests

echo "[4/4] Starting all containers with Docker Compose..."
sudo docker-compose down || true
sudo docker-compose up --build -d

echo ""
echo "=========================================================="
echo "   Deployment Complete!"
PUBLIC_IP=$(curl -s ifconfig.me || curl -s http://169.254.169.254/latest/meta-data/public-ipv4)
echo "   Public IP        : $PUBLIC_IP"
echo "   Eureka Dashboard : http://${PUBLIC_IP}:8761"
echo "   API Gateway URL  : http://${PUBLIC_IP}:8080"
echo "   General Doctors  : http://${PUBLIC_IP}:8080/api/doctors/general-physicians"
echo "=========================================================="
