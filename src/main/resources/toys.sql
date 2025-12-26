CREATE DATABASE demo;
USE demo;

toy_product

CREATE TABLE `toy_product` (
  `toy_id` bigint NOT NULL AUTO_INCREMENT,
  `toy_name` varchar(255) DEFAULT NULL,
  `price` double NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `status` varchar(20) DEFAULT 'ACTIVE',
  PRIMARY KEY (`toy_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci


