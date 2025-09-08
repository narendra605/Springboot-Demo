# 🌱 Spring Boot Demo Project

This is a simple **Spring Boot application** created using **Eclipse** and **Maven**.  
When you run the application, it starts on **port 8080** and displays a welcome message:

Hello, welcome to home page

yaml
Copy code

---

## 🚀 Features
- Spring Boot application starter
- Runs on embedded **Tomcat server**
- REST endpoint for the home page (`/`)
- Maven-based project structure

---

## 📂 Project Structure
Springboot-Demo/
├── src/main/java/webapp/demo/
│ ├── DemoApplication.java # Main Spring Boot application
│ ├── HelloWorld.java # Example controller
│ └── model/Product.java # Sample model class
├── src/main/resources/
│ └── application.properties # App configuration
├── pom.xml # Maven dependencies

yaml
Copy code

---

## ⚙️ How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/narendra605/Springboot-Demo.git
   cd Springboot-Demo
Run the application

bash
Copy code
mvn spring-boot:run
Open in browser

arduino
Copy code
http://localhost:8080
🛠️ Tech Stack
Java

Spring Boot

Maven

Eclipse IDE

📌 Next Steps
Add more REST endpoints (e.g., /about, /contact)

Serve HTML pages using Thymeleaf

Connect to a MySQL database

Write unit tests with JUnit

👨‍💻 Created by Narendra

yaml
Copy code

---

### ✅ What to do:
1. Create a new file in your project root:
Springboot-Demo/README.md

sql
Copy code
2. Paste the above content.  
3. Commit & push:
```bash
git add README.md
git commit -m "Added README.md"
git push

