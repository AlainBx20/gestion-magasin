import java.time.LocalDate;

public class produit {
    private int identifiant;
    private String libelle;
    private String marque;
    public float prix;
    private LocalDate date;

    public produit(int identifiant, String libelle, String marque, float prix, LocalDate date) {
        this.identifiant = identifiant;
        this.libelle = libelle;
        this.marque = marque;
        this.prix = prix;
        this.date = date;
    }

    public String toString() {
        return "Produit{" +
                "id=" + identifiant +
                ", libelle='" + libelle + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", date=" + date +
                '}';
    }

    public void afficher() {
        System.out.println(this.toString());
    }

    // Constructeur vide
    public produit() {}
}
