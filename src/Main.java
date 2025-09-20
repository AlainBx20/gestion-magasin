
public class Main {
    public static void main(String[] args) {
    produit pr1 = new produit(1021,"lait","delice",0,java.time.LocalDate.now());
    produit pr2 = new produit(2510,"yaourt","vitalait",0,java.time.LocalDate.now());
    produit pr3= new produit(3250, "Tomate", "Sicam" , 1.200f,java.time.LocalDate.now());
// QUESTION 3
    pr1.afficher();
    pr2.afficher();
    pr3.afficher();
    // QUESTION 4
    pr1.prix=0.700f;

    System.out.println("le Nouveau prix du produit 1 est: " + pr1.prix);

    pr1.afficher();
// QUESTION 5
    pr2.prix=0.500f;


    System.out.println("le Nouveau prix du produit 2 est: " + pr2.prix);

    pr2.afficher();


    //

    }








}