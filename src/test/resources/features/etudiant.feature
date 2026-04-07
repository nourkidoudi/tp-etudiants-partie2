# language: en
Feature: Calcul de l'âge d'un étudiant
  En tant qu'admin
  Je veux pouvoir calculer l'âge d'un étudiant
  Pour afficher les informations correcte

  Scenario: Étudiant né il y a 22 ans
    Given un étudiant avec la date de naissance "2002-04-07"
    When on calcule son âge
    Then l'âge retourné doit être 23

  Scenario: Étudiant né il y a 25 ans
    Given un étudiant avec la date de naissance "1999-04-07"
    When on calcule son âge
    Then l'âge retourné doit être 26

  Scenario: Étudiant né il y a 20 ans
    Given un étudiant avec la date de naissance "2004-04-07"
    When on calcule son âge
    Then l'âge retourné doit être 21
