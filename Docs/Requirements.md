## Requirements for Inventory and Order system

Differentiation between user and admin through login

### Admin
* This admin should be able to see the product  
* The admin should be able to add new product  
* The admin should be able to add stocks for particular product  
* the admin should be able to adjust the stocks of product  
* the admin should be able to see the stocks movement for a product so he knows how the current stock happened
* admin should be notified/ see order request
* admin should be notified/ see cancel request


### User

* User should be able to see available products with stocks  
* User should be able to buy product/ products  
* User should be able to cancel a request
* User should be able to see status of order


## APIS

| api                    | method | description                                                       |
|------------------------|--------|-------------------------------------------------------------------|
| /auth/login            | post   | login user and assign rbac to session                             |
| /auth/signup           | post   | signup user                                                       |
| /products              | get    | get all the products                                              |
| /products/{id}         | get    | get details of one product                                        |
| /products              | post   | admin is able to add array of product type                        |
| /products/add-stocks   | post   | takes payload array of {id,count(positive)}                       |
| /products/adjust-stock | post   | takes payload array of {id,quantityChange}                        |
| /stock-movements/:id   | get    | gets all the records of of how the stock of a product became that |
| /orders                | get    | get all order request                                             |
| /orders/{id}           | get    | get details of one order                                          |
| /orders/{id}/cancel    | get    | get all the cancelled request                                     |
| /status/:id            | get    | user should be able to see status of order                        |



## Schema

* product

| Field      | dataType     |
|------------|--------------|
| id         | INT          |
| name       | Varchar(128) |
| unit_price | Decimal      |

* inventory

| Field     | dataType |
|-----------|----------|
| ProductId | INT      |
| stock     | INT      |

* stock_movement

| Field           | dataType     |
|-----------------|--------------|
| id              | INT          |
| ProductId       | INT          |
| quantity_change | INT          |
| type            | VarChar(128) |
| reason          | VarChar(128) |
| createdAt       | INT          |
| createdBy       | VarChar(128) |

* order

| Field        | dataType     |
|--------------|--------------|
| order_id     | VarChar(128) |
| user_id      | Varchar(128) |
| status       | Enum         |
| total_amount | Decimal      |
| created_at   | INT          |

* order_items

| Field      | dataType     |
|------------|--------------|
| id         | VarChar(128) |
| Order_id   | Varchar(128) |
| product_id | INT          |
| quantity   | INT          |
| unit_price | Decimal      |


* user

| Field         | dataType      |
|---------------|---------------|
| id            | INT           |
| username      | Varchar(128)  |
| firstname     | Varchar(128)  |
| lastname      | Varchar(128)  |
| type          | Enum          |
| hash_password | Varchar(1028) |

* sessions

| Field       | dataType      |
|-------------|---------------|
| session_id  | Varchar(1028) |
| expire_time | INT           |

