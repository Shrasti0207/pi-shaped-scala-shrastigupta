# Event-Driven Architecture (EDA) - Core Concepts

## What is an Event?

An **event** is a significant change in state or an occurrence that is meaningful in a system. It acts like a signal to inform other parts of the system that something happened.

**Real-world example:**  
When someone finishes a customer order in a restaurant, that’s an event. The event could trigger the kitchen to start cooking, the cashier to prepare the bill, and the waiter to serve the food.

---

## Event-Driven Architecture (EDA) vs Request–Response Architecture

| Aspect               | Event-Driven Architecture (EDA)                  | Request–Response Architecture                |
|----------------------|-------------------------------------------------|----------------------------------------------|
| Communication        | Asynchronous, events are emitted and consumed independently | Synchronous, a request is sent and waits for a response |
| Coupling             | Loosely coupled, components do not need to know about each other | Tightly coupled, client waits for specific service response |
| Scalability          | Easier to scale since components act independently | Scaling can be limited by synchronous calls |
| Fault Tolerance      | More resilient, failures in one service don't block others | Failures can cause the entire request to fail |
| Complexity           | Can be more complex to design and manage         | Simpler to design and understand               |

---

## Using EDA in E-commerce Application Scenarios

- **Placing an order:**  
  When a customer places an order, an "OrderPlaced" event is emitted.

- **Sending confirmation email:**  
  A messaging service listens for "OrderPlaced" events and sends a confirmation email asynchronously.

- **Updating inventory:**  
  Another service listens for these events to adjust inventory counts without slowing down the order placement.

---

## Why is EDA a Good Fit for Microservices and Cloud-Native Systems?

1. **Loose Coupling:** Services can evolve and deploy independently without tight dependencies.
2. **Asynchronous Communication:** Reduces latency and improves system responsiveness by decoupling processes.

---

## How EDA Helps Build Scalable Systems

- It allows services to process events independently, enabling horizontal scaling of individual components.
- It improves system resilience by isolating failures.

---

## Real-World Use Cases Where EDA is Better Than Monolithic Systems

1. **Online Retail Platforms:** Handling millions of user orders and inventory updates simultaneously without blocking users.
2. **Financial Systems:** Processing transactions asynchronously while maintaining consistency and fault tolerance.

---

# Project Details

This project demonstrates an **Event-Driven Architecture (EDA)** using **Spring Boot** and **RabbitMQ** to build a simplified e-commerce system.

- **Producer:** Generates an `OrderPlaced` event whenever a customer places an order.
- **Message Broker:** RabbitMQ routes the events asynchronously.
- **Consumer:** Listens for these events and processes them by simulating order fulfillment.

This architecture highlights **asynchronous communication**, **loose coupling**, and scalable design suitable for microservices and cloud-native environments.

---

## How to Run the Project

### Prerequisites

- Java 11 or later installed
- RabbitMQ server running locally on default port (5672)
- Maven  build tool installed

### Steps

1. **Clone the repository:**

git clone https://github.com/Shrasti0207/pi-shaped-scala-shrastigupta.git


2. **Start RabbitMQ server:**

Make sure RabbitMQ is running locally. If not installed, download and install it from [RabbitMQ downloads](https://www.rabbitmq.com/download.html).

3. **Build and run Spring Boot application:**

Using Maven: ./mvnw clean spring-boot:run



The application will start on `http://localhost:8080`.

---

## API Endpoint and Sample Payload

### Place an order (produce an event)

- **URL:** `POST http://localhost:8080/orders/place`
- **Headers:**  
  Content-Type: `application/json`
- **Body (sample JSON):**
- 
  {
  "orderId": "12345",
  "item": "Laptop",
  "quantity": 2
  }



### What happens?

- The order event is sent asynchronously to RabbitMQ.
- The consumer picks up the event from the queue.
- It simulates order fulfillment by logging the order details.





