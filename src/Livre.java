public class Livre {
    private String titre ;
    private String auteur ;
    private int nbrPages ;
    private double prix ;
    private boolean prixFixe = false;

    Livre(){}
    Livre(String t , String a , int n){
        this.titre =t;
        this.auteur = a;
        this.nbrPages = n;
        this.prix = -1.0;
    }
    Livre(String t , String a , int n , double p){
        this.titre =t;
        this.auteur = a;
        this.nbrPages = n;
        if (prixFixe){
            System.out.println("Le prix est déja fixé");
        }
        else {
            this.prix = p;
            prixFixe = true;
        }
    }

    public int getNbrPages() {
        return nbrPages;
    }

    public void setNbrPages(int nbrPages) {
        this.nbrPages = nbrPages;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (this.prixFixe){
            System.out.println("le prix est déja fixé");
        }else {
            this.prix = prix;
            this.prixFixe = true;
        }
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }


    public String toString(){
        String description = "Description du livre :\n";
        description+="Titre : "+this.titre+"\n";
        description+="Auteur : "+this.auteur+"\n";
        description+="Nombre des pages : "+this.nbrPages+"\n";
        if (this.prix != -1.0){
            description+="Prix : "+this.prix+"dh\n";
        }else{
            description+="Prix : Prix pas encore donné \n";
        }
        return description;
    }

    public boolean prixFixe(){
        return this.prixFixe;
    }

    public int compare(Livre livre){
        if (this.nbrPages == livre.nbrPages){
            return 0;
        } else if (this.nbrPages > livre.nbrPages) {
            return 1;
        }else {
            return -1;
        }
    }

}
