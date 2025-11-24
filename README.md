
---

# ✅ **4. Loan Eligibility Service – README Template**

```markdown
# Loan Eligibility Service (Spring Boot)
A demo Java microservice showcasing how to compute loan eligibility using rules-based scoring logic.

---

## 🚀 Features
- Eligibility rules: income, liabilities, age, employment  
- Weighted scoring engine  
- REST API endpoint `/eligibility/check`  
- Micrometer Prometheus metrics  
- Unit tests  

---

## 📁 Folder Structure
loan-eligibility-service/
├── src/main/java/com/demo/eligibility/
├── src/test/java/com/demo/eligibility/
└── pom.xml


---

## ▶️ Run the Service
```bash
mvn spring-boot:run

📘 API Example

POST /eligibility/check
{
  "salary": 12000,
  "liabilities": 2000,
  "age": 32,
  "existingLoans": 1
}

