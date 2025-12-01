/**
 * @(#) Moniteur.java
 */
package ffssm;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class DiplomeDeMoniteur {

    private final int numeroDiplome;
    private final Plongeur possesseur;

    private List<Embauche> embauches = new ArrayList<>();

    public DiplomeDeMoniteur(Plongeur possesseur, int numeroDiplome) {
        this.numeroDiplome = numeroDiplome;
        this.possesseur = possesseur;
    }

    /**
     * Si ce moniteur n'a pas d'embauche, ou si sa dernière embauche est terminée,
     * ce moniteur n'a pas d'employeur.
     * @return l'employeur actuel de ce moniteur ou null s'il n'en a pas
     */
    public Club employeurActuel() {
        if (embauches.isEmpty()) {
            return null;
        }
        Embauche derniere = embauches.get(embauches.size() - 1);
        // employeur actuel = dernière embauche sans date de fin
        if (derniere.getFin() == null) {
            return derniere.getEmployeur();
        }
        return null;
    }
    
    /**
     * Enregistrer une nouvelle embauche pour cet employeur
     * @param employeur le club employeur
     * @param debutNouvelle la date de début de l'embauche
     */
    public void nouvelleEmbauche(Club employeur, LocalDate debutNouvelle) {   
        // Si une embauche est en cours, on la termine à la date de début de la nouvelle
        if (!embauches.isEmpty()) {
            Embauche derniere = embauches.get(embauches.size() - 1);
            if (derniere.getFin() == null) {
                derniere.setFin(debutNouvelle);
            }
        }
        Embauche e = new Embauche(debutNouvelle, this, employeur);
        embauches.add(e);
    }

    public List<Embauche> emplois() {
        return Collections.unmodifiableList(embauches);
    }

}
