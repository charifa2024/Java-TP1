public class Point {
    private char nom ;
    private double abs;


    Point(char n , double a){
        this.nom = n;
        this.abs = a ;
    }

    Point(Point p){
        this.nom = p.nom;
        this.abs = p.abs;
    }

    public void affiche(){
        System.out.println("voici les informations de cet point : ");
        System.out.println("Nom : "+this.nom);
        System.out.println("Abscisse : "+this.abs);
    }

    public void translate(double arg){
        this.abs+=arg;
        System.out.println("Le point est translaté !");
    }


    static public void main(String[] args){
        Point p = new Point('x' , 3.9);
        p.affiche();
        p.translate(3.1);
        p.affiche();
    }
}
