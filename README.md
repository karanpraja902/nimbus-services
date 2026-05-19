# Nimbus Services

> Polyglot microservices platform using open source technology like Docker and Kubernetes

![](docs/images/logos/v1/cover-small.png)

The main purpose of this repository is to demonstrate a polyglot microservices reference architecture and best practices for containerized environments like Kubernetes. You can find a reference implementation showing modern platform requirements using a fully open source technology stack. The core motivation behind putting together this repo is to have an open architecture, keep it up to date, and keep it relevant with the help of the community.

## Motivation behind creating this Repo?

This architecture is designed to evolve with current industry trends, best practices, and open ideas from the community. Nimbus Services can be used as an architecture playground for teams adopting microservices and cloud native delivery. Having an adaptable and future-proof technology architecture is critical for growing systems.

## System Architecture

You can find the high-level system architecture in the diagram below. It represents different components and open source tools involved in the application and how they interact with each other. Although the diagram says `Google Cloud Platform`, the application can be deployed to any cloud platform. Please visit the [`deployment`](deployment) folder to find which platforms are currently supported.

Please follow our detailed [`Architecture guide here`](docs/architecture.md)

![](docs/images/Nimbus%20Services%20Architecture.svg)

## Demonstration Video

Coming soon

## Getting Started

Interested to contribute to this project and not sure where to start? Please follow our detailed [`Getting started guide`](docs/getting-started.md) for environment setup or knowing repository structure. If you stuck anywhere or need any help from the community, feel free to create an `Issue` for discussion.

## Infrastructure

We are using `Terraform` as our infrastructure as code tool for this project. Initial plan is to provide `terraform` scripts for major cloud platforms to provision required resources.

For detailed information, head over to the [`Infrastructure Guide`](docs/infrastructure.md). The Terraform scripts can be found in the [`deployment/terraform`](deployment/terraform) directory.

## Deployment

This application can be deployed to any major cloud platform. Kubernetes resources are provided under the [`deployment/kubernetes`](deployment/kubernetes) directory. Please refer to the [`Deployment Guide`](docs/deployment.md) for more details.

If you want to run the full application with supporting tools such as database, redis, api-gateway, auth server on your local system, use the script provided at [`tools/docker-compose.sh`](tools/docker-compose.sh).

```bash
cd nimbus-services

# Build image for all services
./tools/build-docker-image.sh

# Start all services
./tools/docker-compose.sh up

# Stop all services
./tools/docker-compose.sh down
```

## Micro Services with Language and Framework

1. Bookstore Web Application - Typescript(Angular)
2. BookService - Java(Spring boot)
3. OrderService - Java(Spring boot)
4. RatingService - NodeJS(Express)
5. PromotionService - Python(Flask)

## Technology Stack & Tools

- Docker
- Kubernetes
- Istio
- SpringBoot
- ExpressJS
- Flask
- Angular
- Keycloak
- Prometheus
- Grafana
- Loki
- Tempo
- APISIX
- Helm
- Kafka
- Redis
- PostgreSQL
- HashiCorp's Vault

## Expected Features

- [x] Cloud Native
- [X] Build once and run everywhere
- [ ] Continious Integration and Continious Delevery(CI/CD)
- [ ] Auto Scaling
- [ ] Centralised Configuration Management
- [ ] Service Discovery
- [ ] Dynamic Routing
- [ ] Distibuted Tracing
- [ ] Infracture Observability
- [ ] Application Insights and Metrics
- [ ] Circuit Breaker/Fault tolerance
- [ ] Centralised Logging
- [ ] Asynchonous Messaging
- [ ] Rate Limiting
- [ ] Load Balancing
- [ ] Retries and Timeouts
- [ ] TLS inter service communication
- [ ] API management
- [X] API Documentation
- [ ] API Analytics
- [ ] API Versioning
- [ ] Self Healing
- [ ] Distibuted Caching
- [ ] Backups and Disaster Recovery
- [ ] Security (Authentiation/Authorization)
- [ ] Efficient Search
- [ ] Adaptable to Change
- [ ] Reproducible

## Want to Contribute?

Your valuable contribution is always precious for us to keep this repository up to date and relevant. If you have some cool idea or new features requirement, please feel free to open a Github issue. We will discuss and take it up from there. For small changes or optimizations, direct pull request are always welcome. Appriciate your help in advance.

## Declaration! :fire:

> For simplicity we have created mono repo with all services source code. Feel free to choose your own style based on your project requirements and size.
