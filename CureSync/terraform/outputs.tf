output "deployment_url" {
  description = "Live Accessible Deployment URL for API Gateway"
  value       = "http://${aws_instance.curesync_docker_host.public_ip}:8080"
}

output "eureka_dashboard_url" {
  description = "Live Accessible URL for Eureka Service Registry"
  value       = "http://${aws_instance.curesync_docker_host.public_ip}:8761"
}

output "docker_host_public_ip" {
  description = "Public IP address of the Docker microservices host"
  value       = aws_instance.curesync_docker_host.public_ip
}

output "rds_postgres_endpoint" {
  description = "Connection endpoint for AWS RDS PostgreSQL"
  value       = aws_db_instance.curesync_postgres.endpoint
}
