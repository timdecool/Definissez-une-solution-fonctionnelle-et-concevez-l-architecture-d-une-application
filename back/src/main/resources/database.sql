CREATE TABLE `user` (
  `user_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `email` varchar(150) UNIQUE NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `last_name` varchar(150),
  `first_name` varchar(150),
  `birth_date` datetime,
  `address_street` varchar(100),
  `address_city` varchar(100),
  `address_postcode` varchar(10),
  `address_country` varchar(100),
  `language` ENUM ('english', 'french', 'spanish', 'german'),
  `role` varchar(10) NOT NULL DEFAULT("CLIENT"),
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL
);

CREATE TABLE `offer` (
  `offer_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `vehicle_category_id` CHAR(36) NOT NULL,
  `departure_agency_id` CHAR(36) NOT NULL,
  `currency_id` CHAR(36) NOT NULL,
  `arrival_agency_id` CHAR(36) NOT NULL,
  `start_datetime` datetime NOT NULL,
  `end_datetime` datetime NOT NULL,
  `price` decimal NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL
);

CREATE TABLE `agency` (
  `agency_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `name` varchar(150) NOT NULL,
  `address_street` varchar(100) NOT NULL,
  `address_city` varchar(100) NOT NULL,
  `address_postcode` varchar(10) NOT NULL,
  `address_country` varchar(100) NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL
);

CREATE TABLE `booking` (
  `booking_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `offer_id` CHAR(36) NOT NULL,
  `user_id` CHAR(36) NOT NULL,
  `driver_last_name` varchar(150) NOT NULL,
  `driver_first_name` varchar(150) NOT NULL,
  `driver_address_street` varchar(100) NOT NULL,
  `driver_address_city` varchar(100) NOT NULL,
  `driver_address_postcode` varchar(10) NOT NULL,
  `driver_address_country` varchar(100) NOT NULL,
  `driver_birthdate` datetime NOT NULL,
  `price` decimal NOT NULL,
  `currency_id` CHAR(36) NOT NULL,
  `departure_city` varchar(100) NOT NULL,
  `arrival_city` varchar(100) NOT NULL,
  `departure_date` datetime NOT NULL,
  `arrival_date` datetime NOT NULL,
  `status` ENUM ('PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED') NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL
);

CREATE TABLE `vehicle_category` (
  `category_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `name` varchar(100) NOT NULL,
  `acriss_code` char(4) NOT NULL
);

CREATE TABLE `currency` (
  `currency_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `iso_code` char(3) NOT NULL,
  `symbol` varchar(5) NOT NULL,
  `decimal_digits` integer NOT NULL
);

CREATE TABLE `payment` (
  `payment_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `booking_id` CHAR(36) NOT NULL,
  `currency_id` CHAR(36) NOT NULL,
  `provider_reference` varchar(255) NOT NULL,
  `amount` decimal NOT NULL,
  `type` ENUM ('CHARGE', 'REFUND') NOT NULL
);

CREATE TABLE `support_request` (
  `request_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `user_id` CHAR(36) NOT NULL,
  `status` ENUM ('PENDING', 'ONGOING', 'COMPLETED') NOT NULL,
  `type` ENUM ('MESSAGE', 'CHAT', 'VIDEOCALL') NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL
);

CREATE TABLE `Message` (
  `message_id` CHAR(36) PRIMARY KEY NOT NULL DEFAULT (UUID()),
  `request_id` CHAR(36) NOT NULL,
  `content` text NOT NULL,
  `author` varchar(100) NOT NULL,
  `author_type` ENUM ('CLIENT', 'SUPPORT') NOT NULL,
  `created_at` datetime NOT NULL
);

ALTER TABLE `offer` ADD FOREIGN KEY (`vehicle_category_id`) REFERENCES `vehicle_category` (`category_id`);

ALTER TABLE `offer` ADD FOREIGN KEY (`departure_agency_id`) REFERENCES `agency` (`agency_id`);

ALTER TABLE `offer` ADD FOREIGN KEY (`currency_id`) REFERENCES `currency` (`currency_id`);

ALTER TABLE `offer` ADD FOREIGN KEY (`arrival_agency_id`) REFERENCES `agency` (`agency_id`);

ALTER TABLE `booking` ADD FOREIGN KEY (`offer_id`) REFERENCES `offer` (`offer_id`);

ALTER TABLE `booking` ADD FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

ALTER TABLE `booking` ADD FOREIGN KEY (`currency_id`) REFERENCES `currency` (`currency_id`);

ALTER TABLE `payment` ADD FOREIGN KEY (`booking_id`) REFERENCES `booking` (`booking_id`);

ALTER TABLE `payment` ADD FOREIGN KEY (`currency_id`) REFERENCES `currency` (`currency_id`);

ALTER TABLE `support_request` ADD FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

ALTER TABLE `Message` ADD FOREIGN KEY (`request_id`) REFERENCES `support_request` (`request_id`);
