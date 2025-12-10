# CV Scanner API (Spring Boot)

A Spring Boot API that scans CVs (PDF, DOC, DOCX, TXT) for email, phone, name, and keywords.  
It normalizes text, extracts contact information, performs keyword matching, calculates match scores, and stores results in MySQL.

---

## Features

- Extract text from PDF, DOC, DOCX, TXT using Apache Tika
- Normalize text for keyword scanning
- Extract email and phone numbers using regex
- Heuristic name extraction
- Keyword matching with occurrence counts and match score
- Stores CVs, scans, and matches in MySQL
- Supports rescanning existing CVs by email

---

## Requirements

- Java 17+
- Maven
- MySQL
- Postman (optional, for testing API)

---

## Setup

1. Clone the repository:

```bash
git clone https://github.com/<YOUR_USERNAME>/cv-scanner-api-springboot.git
cd cv-scanner-api-springboot
