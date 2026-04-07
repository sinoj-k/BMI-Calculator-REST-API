# 🧮 BMI Calculator REST API

A simple **REST API** built using **Java and Spring Boot** that calculates the **Body Mass Index (BMI)** based on a user's weight and height.

This project demonstrates how to build a **basic backend API** using Spring Boot with proper project structure and REST endpoints.

---

# 📌 Features

- Calculate Body Mass Index (BMI)
- Determine BMI health category
- RESTful API design
- Simple and clean project structure
- Easy to test using API tools

---

# 🧠 BMI Formula

BMI is calculated using the formula:

BMI = weight / (height × height)

Where:

- **Weight** is measured in **kilograms (kg)**
- **Height** is measured in **meters (m)**

Example:

Weight = 70 kg  
Height = 1.75 m  

BMI = 70 / (1.75 × 1.75) = **22.86**

---

# 📊 BMI Categories

| BMI Range | Category |
|-----------|----------|
| < 18.5 | Underweight |
| 18.5 – 24.9 | Normal Weight |
| 25 – 29.9 | Overweight |
| ≥ 30 | Obese |

---

# 🛠️ Technologies Used

- Java
- Spring Boot
- Maven
- REST API
- Postman (API Testing)

---

# 📁 Project Structure

```
bmi-calculator-api
│
├── src
│   └── main
│       └── java
│           └── com/example/bmi
│               │
│               ├── controller
│               │      BMIController.java
│               │
│               ├── service
│               │      BMIService.java
│               │
│               └── BmiApplication.java
│
├── pom.xml
└── README.md
```

---

# 🚀 API Endpoint

## Calculate BMI

### Request

```
GET /find
```

### Query Parameters

| Parameter | Type | Description |
|----------|------|-------------|
| weight | double | Weight in kilograms |
| height | double | Height in meters |

---

# 📥 Example Request

```
http://localhost:8080/find?weight=70&height=1.75
```

---

# 📤 Example Response

```
BMI: 22.86 | Category: Normal Weight
```

---

# ▶️ Running the Project

## 1️⃣ Clone the Repository

```
git clone https://github.com/sinoj-k/BMI-Calculator-REST-API.git
```

---

## 2️⃣ Navigate to the Project Directory

```
cd bmi-calculator-api
```

---

## 3️⃣ Run the Application

```
mvn spring-boot:run
```

---

## 4️⃣ Access the API

Open your browser or API client and use:

```
http://localhost:8080/find?weight=70&height=1.75
```

---

# 🧪 Testing the API

You can test the API using:

- Postman
- Browser
- Curl

Example:

```
curl "http://localhost:8080/find?weight=70&height=1.75"
```

---

# 🎯 Future Improvements

- Accept JSON request body
- Add input validation
- Return structured JSON responses
- Add global exception handling
- Integrate Swagger for API documentation
- Deploy the API to cloud platforms like AWS or Render

---

# 👨‍💻 Author

**Sinoj K**

Java | Spring Boot | Backend Development

---

# ⭐ Support

If you found this project useful, please consider giving it a **star ⭐ on GitHub**.
