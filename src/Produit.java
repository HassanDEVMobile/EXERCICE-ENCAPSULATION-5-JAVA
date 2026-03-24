public class Produit {
    private String nom;
    private double prix;
    private int stock=0;

    public String getNom(){
        return nom;
    }
    public double getPrix(){
        return prix;
    }
    public int getStock(){
        return stock;
    }

    public void setNom(String nom){
        this.nom = nom;
    }
    public void setPrix(double prix){
        if(prix<=0){
            System.out.println("Erreur le prix doit etre superieur a Zéro");
        }
        else{
            this.prix = prix;
        }
    }
    public void setStock(int stock){
        if(stock<0){
            System.out.println("Erreur de saisir le stock doit etre superieur ou égal a Zéro");
        }
        else{
            this.stock = stock;
        }
    }
    public boolean estDisponible(){
        if(stock>0){
            return true;
        }
        else{
            return false;
        }
    }
    public void acheter(int quantite){
        if(quantite>0){
            if(quantite<=stock){
                this.stock -= quantite;
                System.out.println("Stock restant = "+this.stock);
            }
            else{
                this.stock = this.stock;
                System.out.println("Stock inssufisant --- solde = "+this.stock);

            }
        }
        else{
            System.out.println("La quantite doit etre superieur a zéros");
        }
    }
}
