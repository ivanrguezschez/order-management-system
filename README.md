# order-management-system
Ejemplo de aplicación de un sistema de gestión de pedidos con una arquitectura de microservicios empleando spring-boot y spring-cloud.

### User Service
Microservicio de usuarios (users).

Base de datos MySQL "order_management_user_db"

CREATE DATABASE order_management_user_db;

USE order_management_user_db;

### Product Service
Microservicio de productos (products).

Base de datos MySQL "order_management_product_db"

CREATE DATABASE order_management_product_db;

USE order_management_product_db;

### Order Service
Microservicio de pedidos (orders).

Base de datos MySQL "order_management_order_db"

CREATE DATABASE order_management_order_db;

USE order_management_order_db;

### Payment Service
Microservicio de pagos (payments).

Base de datos MySQL "order_management_payment_db"

CREATE DATABASE order_management_payment_db;

USE order_management_payment_db;

### Notification Service
Microservicio de notificaciones (notifications).

Base de datos MySQL "order_management_notification_db"

CREATE DATABASE order_management_notification_db;

USE order_management_notification_db;