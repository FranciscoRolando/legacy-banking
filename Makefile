# Makefile for Legacy Banking Modernization Lab
# Commands: make <target>

.PHONY: all help run test jacoco clean docker-up docker-down logs legacy-modernization

all: help ## Show this help message
	@grep -E '^[a-zA-Z_-+]+:.*?## .*$$' $(MAKEFILE_LIST) | sort | awk 'BEGIN {FS = ":.*?## "}; {printf "\033[36m%-20s\033[0m %s\n", $$1, $$2}'

help: ## Show this help message
	@$(MAKE) all

run: ## Run the legacy modernization service with local profile
	@cd services/legacy-modernization && ./mvnw spring-boot:run -Dspring.profiles.active=local

test: ## Run unit tests
	@./mvnw test

jacoco: ## Generate JaCoCo coverage report
	@./mvnw jacoco:report

clean: ## Clean build artifacts
	@./mvnw clean

docker-up: ## Start Docker compose (PostgreSQL)
	@docker-compose -f docker-compose.yml up -d

docker-down: ## Stop Docker compose
	@docker-compose -f docker-compose.yml down

logs: ## Show Docker compose logs
	@docker-compose -f docker-compose.yml logs -f

legacy-modernization: ## Run modernization service with legacy profile
	@cd services/legacy-modernization && ./mvnw spring-boot:run -Dspring.profiles.active=legacy

# Perfil de despliegue en Tomcat
tomcat: ## Run with Tomcat profile
	@cd services/legacy-modernization && ./mvnw spring-boot:run -Dspring.profiles.active=tomcat

# Perfil de despliegue en WildFly
wildfly: ## Run with WildFly profile
	@cd services/legacy-modernization && ./mvnw spring-boot:run -Dspring.profiles.active=wildfly

# Perfil de despliegue en WebLogic
weblogic: ## Run with WebLogic profile
	@cd services/legacy-modernization && ./mvnw spring-boot:run -Dspring.profiles.active=weblogic
