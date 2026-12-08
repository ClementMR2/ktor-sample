-- --------------------------------------------------------
-- Hôte:                         127.0.0.1
-- Version du serveur:           9.2.0 - MySQL Community Server - GPL
-- SE du serveur:                Linux
-- HeidiSQL Version:             12.14.0.7165
-- --------------------------------------------------------

-- pourinit ok de docker
USE etudiants;
-- ------------------------



-- Listage de la structure de la base pour etudiants
CREATE DATABASE IF NOT EXISTS `etudiants` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION = 'N' */;
USE `etudiants`;

-- Listage de la structure de table etudiants. info
CREATE TABLE IF NOT EXISTS `info`
(
    `id`        int NOT NULL AUTO_INCREMENT,
    `firstname` varchar(50)  DEFAULT NULL,
    `lastname`  varchar(50)  DEFAULT NULL,
    `age`       varchar(50)  DEFAULT NULL,
    `image`     varchar(100) DEFAULT NULL,
    KEY `Index 1` (`id`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 57
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;

-- Listage des données de la table etudiants.info : ~10 rows (environ)
INSERT INTO `info` (`id`, `firstname`, `lastname`, `age`, `image`)
VALUES (1, 'Baptiste', 'CHAUVIERE', '20/08/2007', 'http://michael.moser.free.fr/img/2027/CHAUVIERE_Baptiste.jpg'),
       (2, 'Ewan', 'CHEZEAU', '28/08/2007', 'http://michael.moser.free.fr/img/2027/CHEZEAU_Ewan.jpg'),
       (3, 'Yoan', 'COENEN', '05/03/2005', 'http://michael.moser.free.fr/img/2027/COENEN_Yoan.jpg'),
       (4, 'Styvenn', 'DEVILLIERS--COUTOUT', '15/05/2006', 'http://michael.moser.free.fr/img/2027/DEVILLIERS_Styvenn.jpg'),
       (5, 'Florian', 'GERVASONI', '29/05/2007', 'http://michael.moser.free.fr/img/2027/GERVASONI_Florian.jpg'),
       (6, 'Willy', 'JOBLET', '24/07/2006', 'http://michael.moser.free.fr/img/2027/JOBLET_Willy.jpg'),
       (7, 'Lena', 'JOSSO', '29/01/2007', 'http://michael.moser.free.fr/img/2027/JOSSO_Lena.jpg'),
       (8, 'Clément', 'MARRON', '04/03/2006', 'http://michael.moser.free.fr/img/2027/MARRON_Clement.jpg'),
       (9, 'Ayoub', 'MESAOUDI', '24/03/2007', 'http://michael.moser.free.fr/img/2027/MESAOUDI_Ayoub.jpg'),
       (10, 'Mattéo', 'MOREL', '10/03/2006', 'http://michael.moser.free.fr/img/2027/MOREL_Matteo.jpg'),
       (11, 'Eloane', 'MOUTON', '01/03/2007', 'http://michael.moser.free.fr/img/2027/MOUTON_Eloane.jpg'),
       (12, 'Enzo', 'MUNSCH', '08/02/2007', 'http://michael.moser.free.fr/img/2027/MUNSCH_Enzo.jpg'),
       (13, 'Théo', 'PACHOUTINSKY', '30/09/2007', 'http://michael.moser.free.fr/img/2027/PACHOUTINSKY_Theo.jpg'),
       (14, 'Gabriel', 'ROUSSEL', '08/03/2000', 'http://michael.moser.free.fr/img/2027/ROUSSEL_Gabriel.jpg'),
       (15, 'Dénice', 'SERRES', '30/11/200', 'http://michael.moser.free.fr/img/2027/VIDIL_Alexandre.jpg'),
       (16, 'El Mehdi', 'SOUIHI', '30/10/2003', 'http://michael.moser.free.fr/img/2027/SOUIHI_El_Mehdi.jpg'),
       (17, 'Maëlie', 'SPINA--LUTRINGER', '01/09/2007', 'http://michael.moser.free.fr/img/2027/SPINA_Maelie.jpg'),
       (18, 'Alexandre', 'VIDIL', '07/07/2007',  'http://michael.moser.free.fr/img/2027/VIDIL_Alexandre.jpg');


-- Listage de la structure de table etudiants. user
CREATE TABLE IF NOT EXISTS `user`
(
    `id_user`  int         NOT NULL AUTO_INCREMENT,
    `role`     varchar(20) NOT NULL,
    `username` varchar(50) NOT NULL,
    `password` varchar(50) NOT NULL,
    PRIMARY KEY (`id_user`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;

-- Listage des données de la table etudiants.user : ~0 rows (environ)
INSERT INTO `user` (`id_user`, `role`, `username`, `password`)
VALUES (1, 'admin', 'root', 'root'),
       (2, 'user', 'user', 'User07!!');


