# Findora Item Service

## Student Information
- **Student Name:** Charuka Hansaja
- **Student ID:** 241722035
- **Slack Handle:** Charuka (`U0BF12U29NF`)
- **GCP Project ID:** findora-cloud-platform

---

## Project Description
Manages lost and found item listings, categories, locations, and match status queries across the platform.

## Technology Stack & Database
- **Language:** Java 25 / Spring Boot
- **Database:** Non-Relational Database (MongoDB / Firestore)
- **Service Discovery:** Netflix Eureka Client

## Setup / Getting Started Instructions
```bash
mvn clean package -DskipTests
java -jar target/item-service-0.0.1-SNAPSHOT.jar
