# MedSearch – Smart Medical Search Engine

MedSearch is a lightweight medical-focused search engine built using **Spring Boot**, designed to provide users with reliable health-related information from trusted sources.

The application features a Google-like interface, search suggestions, history tracking, and quick-access medical categories.

---

## Features

- Clean Google-style search interface
- Auto-suggestion while typing
- Search history tracking
- Quick access to medical categories
- Trending medical searches
- Daily health tips
- Results from trusted medical sources:
  - WHO
  - CDC
  - Mayo Clinic
  - PubMed
  - NHS
  - MedlinePlus
  - WebMD
  - Cleveland Clinic

---

## Tech Stack

**Backend**
- Java
- Spring Boot
- Thymeleaf

**Frontend**
- HTML
- CSS
- JavaScript

**Build Tool**
- Maven

---

## Project Structure

MedSearch
│
├── src
│ ├── main
│ │ ├── java/com/medsearch
│ │ │ ├── controller
│ │ │ ├── service
│ │ │ └── MedSearchApplication.java
│ │ │
│ │ ├── resources
│ │ │ ├── templates
│ │ │ │ ├── index.html
│ │ │ │ └── results.html
│ │ │ └── static
│ │ │ └── favicon.png
│ │ │
│ └── pom.xml

---

## How to Run the Project

### Prerequisites
- Java 17 or above
- Maven installed

---

### Steps

1. Clone the repository:
git clone https://github.com/your-username/MedSearch.git

2. Navigate to the project folder:
cd MedSearch

3. Run the application:
mvn spring-boot:run

4. Open in browser:
http://localhost:8080

---

### How Search Works

1. User enters a medical query.
2. The system:
   -> Stores the query in search history.
   -> Generates links to trusted medical sites.
3. Results are displayed in a Google-style results page.

---

### Screenshots

**Home Page**
<img width="1919" height="905" alt="image" src="https://github.com/user-attachments/assets/ba09b5ff-157e-4066-befb-0d3024ea2388" />

**Search Results**
<img width="1880" height="908" alt="image" src="https://github.com/user-attachments/assets/b60fa675-83e6-4955-bfdf-022be4aef16a" />

---

### Future Improvements

1. Real-time medical API integration
2. Voice search
3. Dark mode
4. User accounts
5. Advanced ranking algorithm
6. Multilingual support

---

### Author
Sanjay S
Electronics and Communication Engineer
GitHub: https://github.com/sanjaysrinivas021

---

**License**
This project is for educational and demonstration purposes.

