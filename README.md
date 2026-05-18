# Schema Evolution Playground (Avro + Kafka + Schema Registry)

This repository demonstrates **Avro schema design, schema evolution strategies, and Schema Registry integration** using a Kafka-based event-driven setup. It also includes **Apache Kafka cluster visualization using AKHQ** for better observability.

---

## Purpose

The goal of this project is to help understand:

- How Avro schemas are defined and used
- How schema evolution works in real-world systems
- How Confluent Schema Registry manages schema versions
- How Kafka producers and consumers interact using Avro
- How to visualize Kafka topics, messages, and schema metadata using AKHQ

---

## Tech Stack

- Apache Kafka
- Confluent Schema Registry
- Avro (Schema Definition Language)
- AKHQ (Kafka UI / Cluster Visualization Tool)
- Docker & Docker Compose
- Java / Spring Boot (if applicable in your setup)

---

## Key Concepts Covered

### 1. Avro Schema
Avro is used to define structured data formats for Kafka messages.

Example:

```json
{
  "type": "record",
  "name": "Order",
  "namespace": "com.example.avro",
  "fields": [
    { "name": "orderId", "type": "string" },
    { "name": "amount", "type": "double" }
  ]
}
```

---

### 2. Schema Evolution

This project demonstrates how schemas evolve safely over time.

Examples of evolution:

* Adding a new field with a default value
* Changing optional fields
* Maintaining backward and forward compatibility

Schema evolution ensures:

* Producers and consumers remain decoupled
* No breaking changes in production systems

---

### 3. Schema Registry

We use **Confluent Schema Registry** to:

* Store all schema versions
* Enforce compatibility rules
* Ensure safe schema evolution

Flow:

Producer → Schema Registry → Kafka Topic → Consumer


---

### 4. Kafka Integration

Kafka is used as the event streaming backbone.

* Producers publish Avro-encoded messages
* Consumers deserialize messages using Schema Registry
* Topics store versioned event data

---

### 5. AKHQ (Kafka UI)

AKHQ is used for visualizing Kafka clusters.

It helps to:

* View topics and partitions
* Inspect messages in real time
* Monitor consumer groups
* Observe schema-related metadata

---

## Running the Project

### 1. Start Kafka + Schema Registry + AKHQ

docker-compose up -d


---

### 2. Access Services

Kafka Broker: localhost:9092

Schema Registry: http://localhost:8081

AKHQ UI: http://localhost:8080

---


## Schema Evolution Example

### Version 1

```json
{ "name": "orderId", "type": "string" }
```


### Version 2 (Safe Evolution)

```json
{ "name": "orderId", "type": "string" },
{ "name": "status", "type": "string", "default": "PENDING" }
```

---

## Key Benefits

* Prevents breaking changes in event-driven systems
* Enables safe evolution of data contracts
* Improves observability of Kafka ecosystem
* Ensures producer/consumer independence

---

## Learning Outcomes

After exploring this repo, you will understand:

* How Avro schemas work in Kafka
* How Schema Registry enforces compatibility
* How schema evolution is managed in production systems
