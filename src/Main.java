//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Produit produit = new Produit();
       produit.setNom("Diabagate Hassan Ilias");
       produit.setPrix(10000);
       produit.setStock(-80);
       System.out.println("Nom : "+produit.getNom()+" prix = "+produit.getPrix()+" stock = "+produit.getStock());
        System.out.println(produit.estDisponible());
       produit.acheter(300);
    }
}