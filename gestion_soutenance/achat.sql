-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : jeu. 09 fév. 2023 à 11:22
-- Version du serveur : 10.4.21-MariaDB
-- Version de PHP : 8.0.11

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `achat`
--

-- --------------------------------------------------------

--
-- Structure de la table `tb_achat`
--

CREATE TABLE `tb_achat` (
  `numero_serie` varchar(255) NOT NULL,
  `fournisseur` varchar(255) NOT NULL,
  `Telephone` int(9) NOT NULL,
  `materiel` varchar(255) NOT NULL,
  `prix_achat` int(255) NOT NULL,
  `quandite` int(255) NOT NULL,
  `source` varchar(255) NOT NULL,
  `structure` varchar(255) NOT NULL,
  `total` int(11) NOT NULL,
  `taxe` double NOT NULL,
  `taux_tc` double NOT NULL,
  `Dates` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Déchargement des données de la table `tb_achat`
--

INSERT INTO `tb_achat` (`numero_serie`, `fournisseur`, `Telephone`, `materiel`, `prix_achat`, `quandite`, `source`, `structure`, `total`, `taxe`, `taux_tc`, `Dates`) VALUES
('452FGHJ4', 'EST LA PERSEVERENCE', 695852525, 'Ecran HP', 57000, 32, 'minfof', 'SIGIF', 1824000, 1732800, 3502650, '2022-01-01'),
('455DFG', 'EST CAMLOG', 654585252, 'Ecran HP', 35000, 12, 'MINFOF', 'SIGIF', 840000, 798000, 1604750, '17/02/2023'),
('74QD555', 'TEXY SARL', 654213131, 'Cle usb 8GO', 45200, 145, 'minfof', 'celinfo', 6554000, 6226300, 12737360, '09/02/2022'),
('AEe4566', 'EST CAMLOG', 654258845, 'Cle usb 8GO', 15200, 45, 'minfof', 'celinfo', 1368000, 1299600, 2653160, '09/02/2023');

-- --------------------------------------------------------

--
-- Structure de la table `tb_defectueux`
--

CREATE TABLE `tb_defectueux` (
  `numero_serie` varchar(255) NOT NULL,
  `fournisseur` varchar(255) NOT NULL,
  `Telephone` int(9) NOT NULL,
  `materiel` varchar(255) NOT NULL,
  `prix_achat` int(255) NOT NULL,
  `quandite` int(255) NOT NULL,
  `structure` varchar(255) NOT NULL,
  `source` varchar(255) NOT NULL,
  `total` int(255) NOT NULL,
  `taxe` double NOT NULL,
  `taux_tc` double NOT NULL,
  `Dates` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Déchargement des données de la table `tb_defectueux`
--

INSERT INTO `tb_defectueux` (`numero_serie`, `fournisseur`, `Telephone`, `materiel`, `prix_achat`, `quandite`, `structure`, `source`, `total`, `taxe`, `taux_tc`, `Dates`) VALUES
('454DNJSF', 'INTEK SARL', 645852588, 'Cle usb 8GO', 6500, 49, 'Minfof', 'celinfo', 287056, 272703.2, 553561.4, '2/9/23');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `tb_achat`
--
ALTER TABLE `tb_achat`
  ADD PRIMARY KEY (`numero_serie`);

--
-- Index pour la table `tb_defectueux`
--
ALTER TABLE `tb_defectueux`
  ADD PRIMARY KEY (`numero_serie`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
