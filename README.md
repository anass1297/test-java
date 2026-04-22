Rapport de Projet – Atelier d’Art


1. Introduction
Ce projet consiste à concevoir et développer une application Java permettant de gérer un atelier d’art. L’application assure la gestion des œuvres, le suivi des ventes et l’analyse des performances des artistes à travers des filtres et des graphiques.


2. Problématique
Un atelier d’art gère plusieurs œuvres créées par différents artistes et vendues à des clients. Sans un système informatisé, le suivi des œuvres disponibles, des ventes réalisées et l’analyse des artistes les plus performants devient complexe et sujet à des erreurs.
La problématique est donc la suivante : > Comment concevoir une application Java fiable et structurée permettant de gérer efficacement les œuvres d’art, les clients et les ventes, tout en offrant des fonctionnalités d’analyse comme le top des artistes et les statistiques de ventes ?


3. Objectifs du projet
•	Gérer les œuvres d’art disponibles
•	Enregistrer et suivre les ventes
•	Associer chaque vente à un client et une œuvre
•	Filtrer les œuvres par artiste ou catégorie
•	Afficher le top des artistes selon les ventes
•	Générer un graphique des ventes par artiste


4. Description des entités

4.1 Œuvre
•	idOeuvre
•	titre
•	artiste
•	categorie
•	prix

4.2 Client
•	idClient
•	nom
•	email

4.3 VenteArt
•	idVente
•	dateVente
•	œuvre
•	client


               
5.2 Relations

•	Une Œuvre peut être vendue plusieurs fois
•	Un Client peut effectuer plusieurs achats
•	Une VenteArt concerne une seule œuvre et un seul client



6. Modélisation de la base de données
6.1 Schéma relationnel
•	OEUVRE(id_oeuvre, titre, artiste, categorie, prix)
•	CLIENT(id_client, nom, email)
•	VENTE_ART(id_vente, date_vente, id_oeuvre, id_client)


7. Conclusion
Ce projet Atelier d’Art permet de mettre en pratique la programmation orientée objet en Java, la modélisation UML et la conception d’une base de données relationnelle. Il constitue une base solide pour une application de gestion complète pouvant être enrichie par une interface graphique (JavaFX/Swing) et des statistiques avancées.
