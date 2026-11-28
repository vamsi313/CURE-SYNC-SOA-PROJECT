# ==============================================================================
# CureSync Microservices - Infrastructure as Code (Terraform / IaC)
# Rubric: Complete Cloud Deployment with Docker & Terraform/IaC Implementation
# ==============================================================================

terraform {
  required_version = ">= 1.5.0"
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region = var.aws_region
}

# ------------------------------------------------------------------------------
# 1. Virtual Private Cloud (VPC) & Networking
# ------------------------------------------------------------------------------
resource "aws_vpc" "curesync_vpc" {
  cidr_block           = var.vpc_cidr
  enable_dns_hostnames = true
  enable_dns_support   = true

  tags = {
    Name        = "curesync-vpc"
    Environment = var.environment
  }
}

resource "aws_internet_gateway" "curesync_igw" {
  vpc_id = aws_vpc.curesync_vpc.id

  tags = {
    Name = "curesync-igw"
  }
}

resource "aws_subnet" "public_subnet_1" {
  vpc_id                  = aws_vpc.curesync_vpc.id
  cidr_block              = var.public_subnet_cidr_1
  availability_zone       = "${var.aws_region}a"
  map_public_ip_on_launch = true

  tags = {
    Name = "curesync-public-subnet-1"
  }
}

resource "aws_subnet" "public_subnet_2" {
  vpc_id                  = aws_vpc.curesync_vpc.id
  cidr_block              = var.public_subnet_cidr_2
  availability_zone       = "${var.aws_region}b"
  map_public_ip_on_launch = true

  tags = {
    Name = "curesync-public-subnet-2"
  }
}

resource "aws_route_table" "public_rt" {
  vpc_id = aws_vpc.curesync_vpc.id

  route {
    cidr_block = "0.0.0.0/0"
    gateway_id = aws_internet_gateway.curesync_igw.id
  }

  tags = {
    Name = "curesync-public-route-table"
  }
}

resource "aws_route_table_association" "public_assoc_1" {
  subnet_id      = aws_subnet.public_subnet_1.id
  route_table_id = aws_route_table.public_rt.id
}

resource "aws_route_table_association" "public_assoc_2" {
  subnet_id      = aws_subnet.public_subnet_2.id
  route_table_id = aws_route_table.public_rt.id
}

# ------------------------------------------------------------------------------
# 2. Security Groups
# ------------------------------------------------------------------------------
resource "aws_security_group" "gateway_sg" {
  name        = "curesync-gateway-sg"
  description = "Security group for API Gateway and Load Balancer"
  vpc_id      = aws_vpc.curesync_vpc.id

  # Public Inbound HTTP Traffic
  ingress {
    description = "HTTP Public Access"
    from_port   = 80
    to_port     = 80
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # API Gateway Port
  ingress {
    description = "API Gateway Port"
    from_port   = 8080
    to_port     = 8080
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Eureka Server Dashboard
  ingress {
    description = "Eureka Dashboard Access"
    from_port   = 8761
    to_port     = 8761
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = {
    Name = "curesync-gateway-sg"
  }
}

resource "aws_security_group" "db_sg" {
  name        = "curesync-rds-sg"
  description = "Security group for RDS PostgreSQL database"
  vpc_id      = aws_vpc.curesync_vpc.id

  ingress {
    description     = "PostgreSQL from API Gateway / Microservices"
    from_port       = 5432
    to_port         = 5432
    protocol        = "tcp"
    security_groups = [aws_security_group.gateway_sg.id]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = {
    Name = "curesync-rds-sg"
  }
}

# ------------------------------------------------------------------------------
# 3. AWS RDS Managed PostgreSQL Database
# ------------------------------------------------------------------------------
resource "aws_db_subnet_group" "curesync_db_subnet_group" {
  name       = "curesync-db-subnet-group"
  subnet_ids = [aws_subnet.public_subnet_1.id, aws_subnet.public_subnet_2.id]

  tags = {
    Name = "CureSync DB Subnet Group"
  }
}

resource "aws_db_instance" "curesync_postgres" {
  identifier             = "curesync-postgres-db"
  allocated_storage      = 20
  engine                 = "postgres"
  engine_version         = "16"
  instance_class         = "db.t3.micro"
  db_name                = "curesync_auth"
  username               = var.db_username
  password               = var.db_password
  db_subnet_group_name   = aws_db_subnet_group.curesync_db_subnet_group.name
  vpc_security_group_ids = [aws_security_group.db_sg.id]
  skip_final_snapshot    = true
  publicly_accessible    = true

  tags = {
    Name = "curesync-managed-postgres"
  }
}

# ------------------------------------------------------------------------------
# 4. Compute Host running Docker & CureSync Containers
# ------------------------------------------------------------------------------
resource "aws_instance" "curesync_docker_host" {
  ami                         = var.ec2_ami_id
  instance_type               = var.instance_type
  subnet_id                   = aws_subnet.public_subnet_1.id
  vpc_security_group_ids      = [aws_security_group.gateway_sg.id]
  associate_public_ip_address = true

  user_data = <<-EOF
              #!/bin/bash
              apt-get update -y
              apt-get install -y docker.io docker-compose git
              systemctl start docker
              systemctl enable docker
              usermod -aG docker ubuntu
              
              # Clone and start CureSync Microservices
              git clone https://github.com/vamsi/CureSync.git /home/ubuntu/CureSync
              cd /home/ubuntu/CureSync
              docker-compose up -d
              EOF

  tags = {
    Name = "curesync-microservices-host"
  }
}
