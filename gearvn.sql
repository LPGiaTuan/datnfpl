-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: gearvn
-- ------------------------------------------------------
-- Server version	8.0.41

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `authorities`
--

DROP TABLE IF EXISTS `authorities`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `authorities` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(100) DEFAULT NULL,
  `roles` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `authorities`
--

LOCK TABLES `authorities` WRITE;
/*!40000 ALTER TABLE `authorities` DISABLE KEYS */;
INSERT INTO `authorities` VALUES (1,'admin','ROLE_ADMIN'),(2,'tuyen','ROLE_CLIENT'),(3,'linh','ROLE_CLIENT'),(5,'2','ROLE_ADMIN'),(6,'3','ROLE_CLIENT'),(8,'5','ROLE_CLIENT'),(9,'6','ROLE_ADMIN'),(10,'7','ROLE_CLIENT'),(11,'8','ROLE_ADMIN'),(12,'9','ROLE_CLIENT'),(13,'10','ROLE_CLIENT'),(14,'11','ROLE_CLIENT');
/*!40000 ALTER TABLE `authorities` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cart`
--

DROP TABLE IF EXISTS `cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cart` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `price` decimal(20,3) DEFAULT NULL,
  `quantity` int DEFAULT '1',
  `total` decimal(20,3) NOT NULL,
  `photo` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `products` bigint DEFAULT NULL,
  `users` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart`
--

LOCK TABLES `cart` WRITE;
/*!40000 ALTER TABLE `cart` DISABLE KEYS */;
/*!40000 ALTER TABLE `cart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categories`
--

DROP TABLE IF EXISTS `categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categories` (
  `name` varchar(50) NOT NULL,
  PRIMARY KEY (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories`
--

LOCK TABLES `categories` WRITE;
/*!40000 ALTER TABLE `categories` DISABLE KEYS */;
INSERT INTO `categories` VALUES ('Iphone'),('Nubia Red Magic'),('Oppo'),('Realme'),('Samsung'),('Vivo'),('xiaomi');
/*!40000 ALTER TABLE `categories` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `order_details`
--

DROP TABLE IF EXISTS `order_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_details` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `status` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT 'Đang xử lý',
  `total` decimal(20,3) NOT NULL,
  `quantity` int NOT NULL,
  `photo` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `orders` bigint DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_details`
--

LOCK TABLES `order_details` WRITE;
/*!40000 ALTER TABLE `order_details` DISABLE KEYS */;
INSERT INTO `order_details` VALUES (1,'iPhone 14','Giao hàng thành công',23999000.000,1,'iPhone 14.jpg',2),(2,'Oppo Reno10','Đang xử lý',17998000.000,2,'Oppo Reno10.jpg',2),(19,'iPhone 15 Pro Max','Giao hàng thành công',29999.000,1,'iPhone 15 Pro Max.jpg',11),(20,'Oppo Reno10','Giao hàng thành công',62993.000,7,'Oppo Reno10.jpg',12),(21,'Samsung Galaxy S24','Đang xử lý',74997.000,3,'Samsung Galaxy S24.jpg',12),(24,'iPhone 16 Pro Max 1TB Chính Hãng VN/A','Giao hàng thành công',42390000.000,1,'5e9e6a53.jpg',14),(25,'Samsung Galaxy S24 FE 5G 8GB/128GB Chính Hãng','Đang xử lý',12590000.000,1,'e20d221b.jpg',14),(26,'iPhone 16 Plus 512GB Chính Hãng VN/A','Đang xử lý',31990000.000,1,'b2157ce6.jpg',14),(27,'iPhone 16 Pro Max 1TB Chính Hãng VN/A','Giao hàng thành công',42390000.000,1,'5e9e6a53.jpg',15),(28,'iPhone 16 Pro 1TB Chính Hãng VN/A','Đang giao hàng',39990000.000,1,'169becfa.jpg',16),(29,'iPhone 16 Pro Max 1TB Chính Hãng VN/A','Giao hàng thành công',127170000.000,3,'5e9e6a53.jpg',17);
/*!40000 ALTER TABLE `order_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `fullname` varchar(150) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `phone` varchar(15) NOT NULL,
  `address` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `email` varchar(255) NOT NULL,
  `date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `method` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `users` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (11,'e123','0123456789','a122324','pumbaa15192@gmail.com','2025-05-04 17:00:00','COD','7'),(12,'1231312','0123456789','rádfádfasadsa','pumbaa15192@gmail.com','2025-05-04 17:00:00','COD','9'),(14,'tuan','0328000712','hcm','lpgt12@gmail.com','2025-05-21 17:00:00','COD','10'),(15,'tuan','0328000712','hcm','lpgt12@gmail.com','2025-05-21 17:00:00','VNPAY','10'),(16,'tuan','0328000712','ddd','lpgt12@gmail.com','2025-05-21 17:00:00','VNPAY','10'),(17,'tuan','0328000712','ok','lpgt12@gmail.com','2025-05-27 17:00:00','COD','10');
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `price` decimal(20,3) DEFAULT NULL,
  `quantity` int DEFAULT '0',
  `photo` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT 'default-product.png',
  `status` tinyint(1) DEFAULT '0',
  `description` text NOT NULL,
  `category` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=71 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES (9,'iPhone 16 Pro Max 1TB Chính Hãng VN/A',42390000.000,24,'5e9e6a53.jpg',1,'ok','Iphone'),(10,'iPhone 16 Pro 1TB Chính Hãng VN/A',39990000.000,44,'169becfa.jpg',1,'ok','Iphone'),(11,'iPhone 16 Plus 512GB Chính Hãng VN/A',31990000.000,34,'b2157ce6.jpg',1,'ok','Iphone'),(12,'iPhone 16e 512GB Chính Hãng VN/A',25390000.000,24,'46988e35.jpg',1,'ok','Iphone'),(13,'iPhone 15 Plus 256GB Chính Hãng VN/A',21790000.000,24,'6bb97f3f.jpg',1,'ok','Iphone'),(14,'iPhone 15 Pro Max 256GB Máy Đẹp',22690000.000,34,'3ee86280.jpg',1,'ok','Iphone'),(15,'Samsung Galaxy S24 Ultra 12GB/1TB Chính Hãng',35990000.000,35,'8966479a.jpg',1,'ok','Samsung'),(16,'Samsung Galaxy Z Fold6 5G 12GB/512GB Chính Hãng',33990000.000,50,'3e51396f.png',1,'ok','Samsung'),(17,'Samsung Galaxy S25 Ultra 12GB/512GB Chính Hãng',29990000.000,26,'ac6b5684.jpg',1,'ok','Samsung'),(18,'Samsung Galaxy Z Flip6 5G 12GB/256GB Chính Hãng',17990000.000,34,'9efabe84.jpg',1,'ok','Samsung'),(19,'Samsung Galaxy S25 12GB/256GB Chính Hãng',17290000.000,50,'331ca17a.jpg',1,'ok','Samsung'),(20,'OPPO Find N5 5G 16GB/512GB Chính Hãng',39890000.000,35,'7f8e95c1.jpg',1,'ok','Oppo'),(21,'Oppo Find X8 5G 16GB/512GB Chính Hãng',18890000.000,34,'fae39e16.jpg',1,'ok','Oppo'),(22,'OPPO Reno13 5G 12GB/256GB Chính Hãng',13990000.000,44,'cadbba21.jpg',1,'ok','Oppo'),(23,'OPPO Reno13 F 5G 12GB/256GB Chính Hãng',8890000.000,45,'f741dba4.jpg',1,'ok','Oppo'),(24,'Oppo A5 Pro 5G 8GB/256GB Chính Hãng',7590000.000,35,'67e14d73.jpg',1,'ok','Oppo'),(25,'iPhone 15 Pro 256GB Máy Đẹp',19390000.000,35,'9d21fa2c.jpg',1,'ok','Iphone'),(26,'iPhone 16 256GB Chính Hãng VN/A',21790000.000,46,'bed0a796.jpg',1,'ok','Iphone'),(27,'iPhone 15 128GB Chính Hãng VN/A',15390000.000,35,'9bb083a0.jpg',1,'ok','Iphone'),(28,'iPhone 14 Pro 128GB Cũ 99%',13890000.000,45,'e3b3c620.jpg',1,'ok','Iphone'),(29,'iPhone 14 Pro Max 256GB Cũ 99%',18390000.000,50,'77b9530c.jpg',1,'ok','Iphone'),(30,'iPhone 14 Plus 256GB Máy Đẹp',14690000.000,45,'6f608892.jpg',1,'ok','Iphone'),(31,'iPhone 14 128GB Cũ 99%',10190000.000,42,'7412bf9e.jpg',1,'ok','Iphone'),(32,'Phone 13 Pro Max 256GB Cũ 99%',13990000.000,50,'fdc1d94b.jpg',1,'ok','Iphone'),(33,'iPhone 13 Pro 256GB Cũ 99%',11890000.000,45,'89736600.jpg',1,'ok','Iphone'),(34,'iPhone 13 128GB Chính Hãng VN/A',11590000.000,50,'f7a973c8.jpg',1,'ok','Iphone'),(35,'iPhone 12 Pro Max 512GB Cũ 99%',11990000.000,24,'62d8cf5.jpg',1,'ok','Iphone'),(36,'iPhone 12 Pro 256GB Cũ 99%',8390000.000,45,'7b9bc14c.jpg',1,'ok','Iphone'),(37,'iPhone 12 128GB Cũ 99%',7290000.000,34,'d817055c.jpg',1,'ok','Iphone'),(38,'Samsung Galaxy S24 Plus 12GB/256GB Chính Hãng',16990000.000,45,'8ae2a326.jpg',1,'ok','Samsung'),(39,'Samsung Galaxy S24 5G 8GB/512GB Chính Hãng',13790000.000,34,'40467123.jpg',1,'ok','Samsung'),(40,'Samsung Galaxy S24 FE 5G 8GB/128GB Chính Hãng',12590000.000,45,'e20d221b.jpg',1,'ok','Samsung'),(41,'Samsung Galaxy A56 5G 8GB/128GB Chính Hãng',7990000.000,50,'60cef5c0.jpg',1,'ok','Samsung'),(42,'Samsung Galaxy A36 5G 8GB/128GB Chính Hãng',6590000.000,45,'480dad5c.jpg',1,'ok','Samsung'),(43,'Samsung Galaxy M55 5G 8GB/256GB Chính Hãng',7090000.000,35,'8f69cff1.jpg',1,'ok','Samsung'),(44,'Xiaomi 15 Ultra 5G 12GB/512GB Chính Hãng',27990000.000,50,'19e4ce9b.jpg',1,'ok','xiaomi'),(45,'Xiaomi 15 5G 12GB/256GB Chính Hãng',17990000.000,50,'2fb088d3.jpg',1,'ok','xiaomi'),(46,'Xiaomi 14T Pro 12GB/512GB Chính Hãng',13990000.000,50,'c8ecceff.jpg',1,'ok','xiaomi'),(47,'Xiaomi Redmi Note 14 Pro+ 5G 8GB/256GB Chính Hãng',10590000.000,50,'e513c5bf.jpg',1,'ok','xiaomi'),(48,'Xiaomi Redmi Note 14 Pro LTE 8GB/256GB Chính Hãng',6990000.000,50,'39ec5516.jpg',1,'ok','xiaomi'),(49,'Xiaomi Redmi Note 13 Pro 4G 8GB/128GB Chính Hãng',5690000.000,50,'a60993ff.jpg',1,'ok','xiaomi'),(50,'Xiaomi Redmi Note 12 Pro 4G 8GB/256GB Chính Hãng',4490000.000,50,'f070877e.jpg',1,'ok','xiaomi'),(51,'Realme C75 8GB/512GB Chính Hãng',7190000.000,50,'53c77604.jpg',1,'ok','Realme'),(52,'Realme C75x 8GB/256GB Chính Hãng',5490000.000,50,'944a7b83.jpg',1,'ok','Realme'),(53,'Realme C65s 8GB/256GB Chính Hãng',3690000.000,50,'a3f9d749.jpg',1,'ok','Realme'),(54,'Realme Note 60 6GB/128GB Chính Hãng',2990000.000,50,NULL,1,'ok','Realme'),(55,'Realme Note 60x 3GB/64GB Chính Hãng',1990000.000,50,'f92ea0d0.jpg',1,'ok','Realme'),(56,'Điện thoại Vivo X Fold 3 Pro 5G (Màn hình gập siêu cao cấp)',34350000.000,50,'ed4fdfeb.webp',1,'ok','Vivo'),(57,'Điện thoại Vivo X Fold 2 5G (Snapdragon 8 Gen 2)',29950000.000,50,'e98932d0.webp',1,'ok','Vivo'),(58,'Điện thoại Vivo X200 Ultra (Snapdragon 8 Elite)',22950000.000,50,'ce6971f9.webp',1,'ok','Vivo'),(59,'Điện thoại Vivo X100 Ultra 5G (Camera tiềm vọng 200MP - Kết nối vệ tinh)',22950000.000,45,'13449011.webp',1,'ok','Vivo'),(60,'Điện thoại Vivo X300 Ultra 5G (Snapdragon 8 Elte 2)',22950000.000,50,'3fb7b7b.webp',1,'ok','Vivo'),(61,'Điện thoại Vivo X90 Pro Plus (Snapdragon 8 Gen 2)',22750000.000,45,'3bf5b54b.webp',1,'ok','Vivo'),(62,'Điện thoại Vivo X Flip 5G (Snapdragon 8+ Gen 1)',19750000.000,50,'5c0f46d3.webp',1,'ok','Vivo'),(63,'Điện thoại Vivo iQOO 9 Pro',19450000.000,50,'68857491.webp',1,'ok','Vivo'),(64,'Điện thoại Vivo X80 Pro',19450000.000,50,'cf79cdd7.webp',1,'ok','Vivo'),(65,'Điện thoại Nubia Red Magic 9 Pro Plus Bumblebee Transformers Edition',22790000.000,50,'4a5f6710.webp',1,'ok','Nubia Red Magic'),(66,'Điện thoại ZTE Nubia Red Magic 10S Pro Plus',21650000.000,50,'bb09e982.webp',1,'ok','Nubia Red Magic'),(67,'Điện thoại ZTE Nubia Red Magic 10 Ultra (Snapdragon 8 Elite)',18950000.000,50,'e9dee3d8.webp',1,'ok','Nubia Red Magic'),(68,'Điện thoại ZTE Nubia Red Magic 10S Pro (Snapdragon 8 Elite Leading)',18050000.000,50,'f8004855.webp',1,'ok','Nubia Red Magic'),(69,'Điện thoại Nubia Red Magic 10 Pro Plus (Snapdragon 8 Elite - Pin 7050mAh)',17950000.000,50,'7b53f019.webp',1,'ok','Nubia Red Magic'),(70,'Điện thoại ZTE Nubia Red Magic 10 Pro (Snapdragon 8 Elite - Pin 6500mAh)',14950000.000,50,'8b4d9553.webp',1,'ok','Nubia Red Magic');
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `name` varchar(20) NOT NULL,
  PRIMARY KEY (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES ('ROLE_ADMIN'),('ROLE_CLIENT');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `username` varchar(100) NOT NULL,
  `password` varchar(100) NOT NULL,
  `phone` varchar(15) NOT NULL,
  `email` varchar(255) NOT NULL,
  `id` int NOT NULL AUTO_INCREMENT,
  `totalSpent` decimal(19,2) DEFAULT '0.00',
  `total_spent` decimal(19,2) DEFAULT '0.00',
  `active` tinyint(1) DEFAULT '1',
  `address` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES ('admin','$2a$10$56nFtJHkpLsHAgz5Oq3dZOPTF84XgLLKXu97TLkl6yIRZKBimw022','0123456789','admin@example.com',8,0.00,0.00,0,NULL),('pumbaa15192@gmail.com','$2a$10$0lMb85IIVYSUFkoZEQzBXOeo1aa3gIZDJ1VX4mdAtI7f6O3Ta.YmS','0123456789','pumbaa15192@gmail.com',9,0.00,137990.00,0,NULL),('tuan','$2a$10$1zWqc0R43gGj76uLBHzEau41eeP3vFeyyGM/ssLlJHqotMbFHgSiS','0328000712','lpgt12@gmail.com',10,0.00,NULL,1,NULL),('tuan1','$2a$10$pqxNsqlmPdTNfufCiJuw3.BQeJiwyrKN/YXK4HUwLEvrgLjaujnha','0328000712','ltuan6974@gmail.com',11,0.00,NULL,0,NULL);
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-28 21:10:47
