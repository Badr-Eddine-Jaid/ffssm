package ffssm;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Plongeur extends Personne {

    private int niveau;
    private GroupeSanguin groupeSanguin;
    private List<Licence> licences = new ArrayList<>();

    public Plongeur(String nom) {
        super(nom);
    }

    public Plongeur(String numeroINSEE,
                    String nom,
                    String prenom,
                    String adresse,
                    String telephone,
                    LocalDate naissance,
                    int niveau,
                    GroupeSanguin groupeSanguin) {
        super(nom);
        this.numeroINSEE = numeroINSEE;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.naissance = naissance;
        this.niveau = niveau;
        this.groupeSanguin = groupeSanguin;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public GroupeSanguin getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(GroupeSanguin groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public List<Licence> getLicences() {
        return licences;
    }

    public void ajouteLicence(Licence l) {
        licences.add(l);
    }

    public Licence nouvelleLicence(String numero, LocalDate delivrance, Club club) {
        Licence l = new Licence(this, numero, delivrance, club);
        licences.add(l);
        return l;
    }

    public Licence derniereLicence() {
        if (licences.isEmpty()) {
            return null;
        }
        return licences.get(licences.size() - 1);
    }
}
