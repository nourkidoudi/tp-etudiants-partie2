package com.example.etudiants;

import com.example.etudiants.entity.Etudiant;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import java.time.LocalDate;

/**
 * Q3: Cucumber step definitions for age calculation testing
 */
public class EtudiantSteps {

    private Etudiant etudiant;
    private int age;

    @Given("un étudiant avec la date de naissance {string}")
    public void unEtudiantAvecLaDateDeNaissance(String date) {
        etudiant = Etudiant.builder()
                .id(1L)
                .cin("12345678")
                .nom("Test Student")
                .dateNaissance(LocalDate.parse(date))
                .email("test@univ.tn")
                .anneePremiereInscription(2020)
                .build();
    }

    @When("on calcule son âge")
    public void onCalculeSonAge() {
        age = etudiant.age();
    }

    @Then("l'âge retourné doit être {int}")
    public void lAgeRetourneDoitEtre(int expectedAge) {
        Assertions.assertEquals(expectedAge, age);
    }
}
