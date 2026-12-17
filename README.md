# Banking Payment System – End-to-End DevOps Project

A hands-on Banking Payment System project demonstrating application development, CI/CD automation, containerization, Kubernetes deployment, GitOps and monitoring.

## Project Overview

This project demonstrates how a Spring Boot application can be built, tested, containerized, security-scanned, deployed to Kubernetes and monitored using modern DevOps tools.

The application provides REST APIs for customer management and uses PostgreSQL as its database.

## Architecture

```text
Developer
   |
   v
GitHub Repository
   |
   v
Jenkins CI Pipeline
   |
   +--> Maven Build & Unit Tests
   |
   +--> JaCoCo Code Coverage
   |
   +--> SonarQube Code Analysis
   |
   +--> Docker Image Build
   |
   +--> Trivy Security Scan
   |
   v
Docker Hub
   |
   v
Kubernetes (Kind Cluster)
   |
   +--> Spring Boot Application (2 Replicas)
   |
   +--> PostgreSQL Database
   |
   v
ArgoCD GitOps
   |
   v
Prometheus --> Grafana
```

## Technology Stack

| Category | Tools |
|---|---|
| Application | Java 17, Spring Boot 4 |
| Backend APIs | Spring MVC / REST |
| Database | PostgreSQL 16 |
| Build | Maven |
| Version Control | Git, GitHub |
| CI/CD | Jenkins |
| Code Quality | SonarQube |
| Test Coverage | JaCoCo |
| Containerization | Docker, Docker Compose |
| Image Security | Trivy |
| Container Registry | Docker Hub |
| Orchestration | Kubernetes (Kind) |
| Kubernetes Configuration | Kustomize |
| GitOps | ArgoCD |
| Monitoring | Prometheus |
| Visualization | Grafana |

## Application Features

- REST API-based customer management.
- PostgreSQL database integration.
- Create, retrieve and delete customer records.
- Spring Boot Actuator health monitoring.
- Prometheus application metrics endpoint.
- Environment-based database configuration.

## CI/CD Pipeline

The Jenkins pipeline automates the following stages:

1. **Checkout:** Fetch source code from GitHub.
2. **Build:** Compile and package the Spring Boot application using Maven.
3. **Unit Tests:** Execute application tests.
4. **Code Coverage:** Generate JaCoCo coverage reports.
5. **SonarQube Analysis:** Analyze source code quality.
6. **Docker Build:** Build the application container image.
7. **Trivy Scan:** Scan the Docker image for security vulnerabilities.
8. **Docker Hub Push:** Publish the image to Docker Hub.

## Docker

The application is containerized using a multi-stage Dockerfile.

The runtime container runs as a non-root user to follow container security best practices.

Docker Compose is used to run the application with the existing PostgreSQL Docker service.

## Kubernetes Deployment

The application is deployed on a three-node Kind Kubernetes cluster.

- One control-plane node.
- Two worker nodes.
- Two application replicas.
- Kubernetes Deployment and Service resources.
- Kubernetes Secret for database credentials.
- PostgreSQL connectivity through a Kubernetes Service and Endpoints.
- Kustomize for managing Kubernetes manifests.

## GitOps with ArgoCD

ArgoCD manages the Kubernetes application using GitOps principles.

The Kubernetes manifests are stored in the GitHub repository.

ArgoCD monitors the configured Git branch and synchronizes Kubernetes resources with the desired configuration stored in Git.

## Monitoring with Prometheus and Grafana

Prometheus collects Spring Boot application metrics through:

`/actuator/prometheus`

Grafana visualizes application and runtime metrics.

The monitoring dashboard includes:

- Application availability.
- JVM memory usage.
- CPU utilization.
- HTTP request rate.
- Average HTTP response time.
- Application uptime.

## Repository Structure

```text
banking-payment-system/
│
├── src/
│   ├── main/
│   └── test/
│
├── k8s/
│   └── base/
│       ├── deployment.yaml
│       ├── service.yaml
│       ├── database-service.yaml
│       └── kustomization.yaml
│
├── Dockerfile
├── compose.yaml
├── Jenkinsfile
├── pom.xml
├── mvnw
└── README.md
```

## Local Setup

### Prerequisites

- Java 17
- Maven
- Docker
- PostgreSQL
- Git

### Clone the repository

```bash
git clone https://github.com/SunderMohanSoren/banking-payment-system.git

cd banking-payment-system
```

### Configure database environment variables

Set the database configuration in your local environment:

```bash
export DB_URL=jdbc:postgresql://localhost:5433/bankingdb
export DB_USERNAME=bankinguser
export DB_PASSWORD='<your-database-password>'
```

Do not commit real passwords or secret credentials to GitHub.

### Build the application

```bash
./mvnw clean verify
```

### Run the application

```bash
./mvnw spring-boot:run
```

Application URL:

`http://localhost:8090`

### Verify application health

```bash
curl http://localhost:8090/actuator/health
```

### Verify customer API

```bash
curl http://localhost:8090/api/customers
```

## Docker Hub Image

Docker Hub repository:

https://hub.docker.com/r/deep2025sms/banking-payment-system

Current metrics-enabled image:

`deep2025sms/banking-payment-system:boot4-metrics-v1`

## Monitoring URLs

For the local Kubernetes lab, the following services can be accessed using port forwarding:

| Service | Local URL |
|---|---|
| Application | http://localhost:8092 |
| Prometheus | http://localhost:9091 |
| Grafana | http://localhost:3000 |
| ArgoCD | https://localhost:9090 |

These URLs require the corresponding port-forwarding sessions to be running.

## Key DevOps Learnings

- Implemented a Jenkins CI/CD pipeline.
- Integrated SonarQube and JaCoCo.
- Built and published Docker images.
- Performed container vulnerability scanning using Trivy.
- Deployed applications on Kubernetes.
- Managed Kubernetes resources using Kustomize.
- Implemented GitOps using ArgoCD.
- Configured application monitoring using Prometheus and Grafana.
- Troubleshot application, database, Docker, Jenkins and Kubernetes issues.

## Future Enhancements

- Build a React-based customer-facing frontend.
- Implement secure user authentication and authorization.
- Add payment transaction workflows.
- Configure Grafana alerting.
- Enable persistent monitoring storage.
- Add Terraform-based infrastructure provisioning.
- Explore cloud deployment on AWS.

## Author

**Sunder Mohan Soren**

DevOps | Application Support | Linux | Docker | Kubernetes | Jenkins | CI/CD

GitHub: https://github.com/SunderMohanSoren
