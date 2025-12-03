SET FOREIGN_KEY_CHECKS=0
;

DROP TABLE IF EXISTS `cart_products` CASCADE
;

DROP TABLE IF EXISTS `carts` CASCADE
;

DROP TABLE IF EXISTS `products` CASCADE
;

CREATE TABLE `cart_products`
(
	`cart_id` INT NOT NULL,
	`product_id` INT NOT NULL,
	CONSTRAINT `PK_cart_products` PRIMARY KEY (`cart_id` ASC, `product_id` ASC)
)
;

CREATE TABLE `carts`
(
	`id` INT NOT NULL AUTO_INCREMENT,
	`customer_id` INT NOT NULL,
	`status` VARCHAR(3) NULL,
	`total` DECIMAL(18,2) NULL,
	CONSTRAINT `PK_carts` PRIMARY KEY (`id` ASC)
)
;

CREATE TABLE `products`
(
	`id` INT NOT NULL AUTO_INCREMENT,
	`name` VARCHAR(50) NOT NULL,
	`code` VARCHAR(10) NOT NULL,
	`price` DECIMAL(18,2) NOT NULL,
	CONSTRAINT `PK_products` PRIMARY KEY (`id` ASC)
)
;

ALTER TABLE `cart_products` 
 ADD INDEX `IXFK_cart_products_carts` (`cart_id` ASC)
;

ALTER TABLE `cart_products` 
 ADD INDEX `IXFK_cart_products_products` (`product_id` ASC)
;

ALTER TABLE `cart_products` 
 ADD CONSTRAINT `FK_cart_products_carts`
	FOREIGN KEY (`cart_id`) REFERENCES `carts` (`id`) ON DELETE Restrict ON UPDATE Restrict
;

ALTER TABLE `cart_products` 
 ADD CONSTRAINT `FK_cart_products_products`
	FOREIGN KEY (`product_id`) REFERENCES `products` (`id`) ON DELETE Restrict ON UPDATE Restrict
;

SET FOREIGN_KEY_CHECKS=1
;

