# Smart Student Result Analyzer

A beginner-friendly Java web application using Java 17, Spring Boot, HTML and CSS.

## Run locally
1. Install Java JDK 17+ and Maven.
2. Open this folder in a terminal.
3. Run `mvn spring-boot:run`.
4. Visit http://localhost:8080

## Publish publicly
This project includes a Dockerfile for deployment on Render.
1. Create a GitHub account and a new repository.
2. Upload the contents of this project to the repository.
3. Sign in to https://render.com and create a new Web Service.
4. Connect the GitHub repository and choose Docker as the runtime.
5. Deploy. Render will provide a public URL ending in onrender.com.
6. Share that URL. Free hosting availability and sleep limits may change.

## Features
- Student name and five subject marks
- Total, percentage and grade
- Pass/fail result (35 marks minimum in each subject)
- Performance category, highest/lowest mark and motivational feedback
- Input validation

## Java concepts
Arrays, loops, variables, classes, objects, methods, if-else conditions and a Spring Boot REST endpoint.

## Grade rules
A+ 90%+, A 80%+, B 70%+, C 60%+, D 50%+, E below 50% if passed. Any subject below 35 results in F / FAIL.
