public class Personne {
    private String CIN ;
    private String Nom ;
    private String Prenom ;
    private String Email ;
    private int Age ;

    Personne(String cin , String nom , String prenom , String email , int age){
        this.CIN = cin ;
        this.Nom = nom ;
        this.Prenom = prenom ;
        this.Email = email ;
        this.Age = age ;
        System.out.println("un nouveau persnne a étè ajouter !");
    }


    public void afficherPersonne(){
        System.out.println("voici les informations de cette personne : ");
        System.out.println("CIN : "+ this.CIN);
        System.out.println("Nom : "+this.Nom);
        System.out.println("Prénom : "+this.Prenom);
        System.out.println("Email : "+this.Email);
        System.out.println("Age : "+this.Age);
        System.out.println();
    }


    static public void main(String[] args){
        System.out.println("Exercice1");

        Personne user = new Personne("NB12234" , "lastname" , "firstname" , "email@gmail.com" , 20);
        user.afficherPersonne();
    }
}
