#!/bin/bash
set -e

echo "=========================================================="
echo "   CureSync Microservices - Automated Cloud Deployment"
echo "=========================================================="

echo "[0/5] Setting up 4GB Swap Space for smooth multi-service execution..."
if [ ! -f /swapfile ]; then
    sudo fallocate -l 4G /swapfile || sudo dd if=/dev/zero of=/swapfile bs=1M count=4096
    sudo chmod 600 /swapfile
    sudo mkswap /swapfile
    sudo swapon /swapfile
    echo '/swapfile none swap sw 0 0' | sudo tee -a /etc/fstab
fi

echo "[1/5] Installing Docker, Docker Compose, OpenJDK 17, and Maven..."
sudo apt update -y
sudo apt install -y docker.io docker-compose openjdk-17-jdk maven

echo "[2/5] Enabling Docker service..."
sudo systemctl enable --now docker
sudo usermod -aG docker $USER || true

echo "[3/5] Building microservice JARs..."
export MAVEN_OPTS="-Xmx1024m"
mvn clean package -DskipTests

echo "[4/5] Starting all containers with Docker Compose..."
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
