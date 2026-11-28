# SupplyManagmentApi

-An API for managing the supplies of a restaurant that is planned to be finished at the end of December 2026

# Purpose

- Stores details of all the supplies of a restaurant like product quantity expire date and price
- Stores the details for all the recipies of the restaurant
- Execute orders and updates the quantity of the products on database
- Εstimates the quantity of products the restaurant needs—ensuring it is neither too small, which would lead to shortages, nor too large, which would result in the products expiring

# Features

- User Authentication
- User Authorization
- Product quantity Managment
- Prediction of the quantity of the products the restaurant needs

#Built with

- PostgreSQL
- Java
- Spring Securiry
- Spring Data JPA

#Requirements

- PostgreSQL v.14
- Java v.25
- Spring Boot v.6
- Spring Securiry v.6
- Spring Data JPA v.6

#Installation 

-step 1: install java

-step 2: on git press git clone https://github.com/p18056/SupplyManagmentApi

-step 3: go to application.properties and whrite 

spring.datasource.url=jdbc:postgresql:{your connection string}

spring.datasource.username={your username}

spring.datasource.password={your password}

-step 4: compile


#Future improvements

- Front end
- Managing the price of the recipies based on various parameters
- Promoting recipes using products with an approaching expiration date through discounts and special offers
