#GetFood

Project Overview

GetFood is an online food ordering website that allows customers to browse menus, add food items to their cart, and make purchases. It also provides admin tools to manage products, categories, orders, and user details efficiently.

Features





#Customer Features:





Browse restaurant menus.



Add food items to a shopping cart.



Place orders securely.



#Admin Tools:





Add and manage food products.



Create and manage food categories.



Monitor and manage customer orders.



Manage user details and accounts.

Technologies Used

#Backend





Java: A platform-independent, object-oriented, secure, and robust programming language. Java applications can be written on one machine and run on any machine with a Java Virtual Machine (JVM).



Spring Boot: A framework for building production-ready applications with minimal configuration.



Spring Data JPA with Hibernate: Used for seamless database integration and management.



Spring Security: Provides robust security features for authentication and authorization.



MySQL: A relational database management system for storing and managing data.


#Frontend





HTML: For structuring the web pages.



CSS: For styling and layout design.



JavaScript: For interactive client-side functionality.



Thymeleaf: A server-side Java template engine for dynamic web content rendering.

Setup Instructions





Prerequisites:





Java Development Kit (JDK) 17 or higher.



MySQL Server.



Maven for dependency management.



A modern web browser.



Installation:





Clone the repository:

git clone https://github.com/MADHAVASANWAD/GetFood.git



Navigate to the project directory:

cd GetFood



Configure the MySQL database in application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/getfood
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update



Build and run the application using Maven:

mvn spring-boot:run



Access the application at http://localhost:8081/home.



Admin Access:





Use the admin credentials (configured in the database) to access admin tools at /admin.

Project Structure





src/main/java: Contains Java source code, including controllers, services, repositories, and models.



src/main/resources: Includes configuration files (application.properties) and static resources (HTML, CSS, JavaScript, Thymeleaf templates).



src/main/resources/templates: Thymeleaf templates for rendering dynamic web pages.



src/main/resources/static: Static assets like CSS and JavaScript files.

Usage





Customers: Browse the menu, add items to the cart, and proceed to checkout for payment.



Admins: Log in to the admin panel to add/edit products and categories, manage orders, and view user details.

