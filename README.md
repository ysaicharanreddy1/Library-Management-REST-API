# Library Management REST API

A simple Library Management backend project developed using Java and Spring Boot.
This project allows users to add, view, update, and delete books using REST APIs.

---

# Technologies Used

* Java
* Spring Boot
* H2 Database
* Maven
* Eclipse STS
* Postman

---

# Project Structure

```text id="zgh8zm"
libraryapi
│
├── src/main/java
│   ├── controller
│   ├── model
│   └── repository
│
├── src/main/resources
│   └── application.properties
│
├── pom.xml
```

---

# How to Run This Project

1. Install Java JDK, Eclipse STS, and Postman.

2. Download project ZIP from GitHub repository.

3. Extract the ZIP file.

4. Open Eclipse STS.

5. Import project using:

```text id="n5z4r5"
File → Import → Maven → Existing Maven Projects
```

6. Select the extracted project folder and click Finish.

7. Open:

```text id="smczxh"
LibraryapiApplication.java
```

8. Run using:

```text id="jpk9yj"
Run As → Spring Boot App
```

9. Open browser:

```text id="wwxrrf"
http://localhost:8080/books
```

10. Use Postman to test POST, PUT, GET, and DELETE APIs.

---

# API Endpoints

| Method | Endpoint    | Description   |
| ------ | ----------- | ------------- |
| GET    | /books      | Get all books |
| POST   | /books      | Add new book  |
| PUT    | /books/{id} | Update book   |
| DELETE | /books/{id} | Delete book   |

---

# Conclusion

This project demonstrates a simple RESTful API using Spring Boot and Java for performing CRUD operations in a Library Management System.

---
<img width="1362" height="723" alt="image" src="https://github.com/user-attachments/assets/15346c2f-a652-415c-a45a-bf0d42f0213d" />

---
<img width="1365" height="719" alt="image" src="https://github.com/user-attachments/assets/507ddf55-8acb-407f-84b3-616583b65c88" />

---
<img width="1280" height="629" alt="image" src="https://github.com/user-attachments/assets/df3693ef-0958-41a6-87cc-92ddc53db148" />
