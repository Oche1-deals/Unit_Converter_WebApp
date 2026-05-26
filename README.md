# 🔄 Unit Converter Web App (Spring Boot + Thymeleaf)

A simple web-based unit converter built using **Spring Boot**, **Thymeleaf**, and **Java**.  
It allows users to convert between different units of measurement including **length, weight, and temperature**.

---

## 🚀 Features

- Convert **Length** (mm, cm, m, km, inch, foot, yard, mile)
- Convert **Weight** (mg, g, kg, ounce, pound)
- Convert **Temperature** (Celsius, Fahrenheit, Kelvin)
- Simple and clean web interface
- Server-side rendering using Thymeleaf
- Preserves user input after conversion

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring MVC
- Thymeleaf
- Maven

---

## 📂 Project Structure


src/main/java/com/yourpackage/   
│    
├── controller/  
│ └── ConverterController.java  
│  
├── service/  
│ └── ConversionService.java  
│
└── UnitConverterApplication.java

src/main/resources/  
│  
├── templates/ 

│ ├── index.html   
│ ├── length.html  
│ ├── weight.html  
│ └── temperature.html  
│
└── application.properties


---

## ⚙️ How It Works

### Length & Weight Conversion
Uses a **base unit approach**:


Input → Base Unit → Output Unit

Example:
- Meter used as base for length
- Kilogram used as base for weight

---

### Temperature Conversion
Uses **formula-based conversion**:


Celsius ↔ Fahrenheit ↔ Kelvin


Because temperature is not linear, it requires mathematical transformations instead of simple multipliers.

---

## ▶️ How to Run the Project

### 1. Clone repository
```bash
git clone https://github.com/Oche1-deals/Unit_Converter_WebApp.git
2. Navigate into project
cd unit-converter
3. Run with Maven
mvn spring-boot:run
4. Open in browser
http://localhost:8080


📌 Routes
Page	URL
Home	/
Length Converter	/length
Weight Converter	/weight
Temperature Converter	/temperature

🧠 What I Learned
Spring Boot MVC architecture
Thymeleaf template rendering
Handling form submissions with @RequestParam
Building reusable service-layer logic
Unit conversion logic design (linear vs formula-based systems)

🚀 Future Improvements
Add API (REST endpoints)
Add frontend framework (React/Vue)
Add conversion history
Add dark mode UI
Add more unit categories (speed, area, energy)

👨‍💻 Author
Built by: ODOH RAPHAEL 
GitHub: https://github.com/Oche1-deals

Project Link: https://roadmap.sh/projects/unit-converter