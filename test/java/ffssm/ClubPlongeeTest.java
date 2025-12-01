package ffssm;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class ClubPlongeeTest {

    @Test
    public void testLicenceEstValideBoundaries() {
        Plongeur p = new Plongeur("Plongeur A");
        Club club = new Club(null, "ClubTest");
        LocalDate delivrance = LocalDate.of(2020, 1, 1);
        Licence l = new Licence(p, "L1", delivrance, club);
        p.ajouteLicence(l);

        assertTrue(l.estValide(delivrance));
        assertTrue(l.estValide(delivrance.plusYears(1).minusDays(1)));
        assertFalse(l.estValide(delivrance.minusDays(1)));
        assertFalse(l.estValide(delivrance.plusYears(1)));
        assertFalse(l.estValide(delivrance.plusYears(1).plusDays(1)));
    }

    @Test
    public void testPlongeeConformeEtNonConforme() {
        Plongeur pValide = new Plongeur("Valide");
        Plongeur pNonValide = new Plongeur("NonValide");
        Club club = new Club(null, "ClubTest");
        LocalDate datePlongee = LocalDate.of(2020, 6, 1);

        Licence lValide = new Licence(pValide, "L-VAL", LocalDate.of(2020, 1, 1), club);
        pValide.ajouteLicence(lValide);

        Site site = new Site("SiteTest", "Details");
        DiplomeDeMoniteur mon = new DiplomeDeMoniteur(new Plongeur("Moniteur"), 1);

        Plongee plongee = new Plongee(site, mon, datePlongee, 30, 60);
        plongee.ajouteParticipant(pValide);
        assertTrue(plongee.estConforme());

        plongee.ajouteParticipant(pNonValide);
        assertFalse(plongee.estConforme());
    }

    @Test
    public void testClubPlongeesNonConformesEtOrganisePlongee() {
        Club club = new Club(null, "ClubTest");
        Site site = new Site("Site1", "Details");
        DiplomeDeMoniteur mon = new DiplomeDeMoniteur(new Plongeur("Moniteur"), 1);
        LocalDate date = LocalDate.of(2020, 6, 1);

        Plongee pConforme = new Plongee(site, mon, date, 20, 30);
        Plongee pNonConforme = new Plongee(site, mon, date, 10, 20);

        Plongeur pValid = new Plongeur("Good");
        Licence l = new Licence(pValid, "L1", LocalDate.of(2020, 1, 1), club);
        pValid.ajouteLicence(l);
        pConforme.ajouteParticipant(pValid);

        Plongeur pNoLic = new Plongeur("NoLic");
        pNonConforme.ajouteParticipant(pNoLic);

        club.organisePlongee(pConforme);
        club.organisePlongee(pNonConforme);

        Set<Plongee> nonConf = club.plongeesNonConformes();
        assertTrue(nonConf.contains(pNonConforme));
        assertFalse(nonConf.contains(pConforme));

        assertThrows(IllegalArgumentException.class, () -> club.organisePlongee(null));
    }

    @Test
    public void testDiplomeDeMoniteurEmploisEtEmployeurActuel() {
        Plongeur possesseur = new Plongeur("MoniteurX");
        DiplomeDeMoniteur mon = new DiplomeDeMoniteur(possesseur, 42);

        Club c1 = new Club(mon, "Club A");
        Club c2 = new Club(mon, "Club B");

        assertNull(mon.employeurActuel());

        LocalDate debut1 = LocalDate.of(2020, 3, 1);
        mon.nouvelleEmbauche(c1, debut1);
        assertEquals(c1, mon.employeurActuel());

        LocalDate debut2 = LocalDate.of(2021, 4, 1);
        mon.nouvelleEmbauche(c2, debut2);
        assertEquals(c2, mon.employeurActuel());

        assertEquals(2, mon.emplois().size());
        Embauche e1 = mon.emplois().get(0);
        Embauche e2 = mon.emplois().get(1);
        assertEquals(debut2, e1.getFin());
        assertNull(e2.getFin());
        assertEquals(c1, e1.getEmployeur());
        assertEquals(mon, e1.getEmploye());
    }

    @Test
    public void testPlongeurLicencesAndDerniereLicence() {
        Plongeur p = new Plongeur("Diver");
        Club club = new Club(null, "ClubT");
        Licence l1 = new Licence(p, "001", LocalDate.of(2019, 1, 1), club);
        Licence l2 = new Licence(p, "002", LocalDate.of(2021, 2, 1), club);
        p.ajouteLicence(l1);
        p.ajouteLicence(l2);

        assertEquals(2, p.getLicences().size());
        assertEquals(l2, p.derniereLicence());
    }
}
