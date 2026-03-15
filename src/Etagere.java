public class Etagere {
    private int nbrLivre ;
    private Livre[] livres = new Livre[nbrLivre];

    Etagere(int nbr){
        this.nbrLivre = nbr;
    }

    public int size(){
        int count = 0;
        for (Livre lvr : livres){
            if(lvr != null){
                count++;
            }
        }
        return count;
    }
    public void status (){
        System.out.println("Le nombre de livre que l'\étagère peut contenir : "+nbrLivre+" livre");
        int count = this.size();
        System.out.println("cet étagère contient "+count+" livre");
    }

    public void ajouter(Livre livre){
        if(this.nbrLivre == this.size()){
            System.out.println("l\'étagère est déja plein");
        }else {
            livres[this.size() - 1] = livre;
        }
    }


    public Livre getLivre(int index){
        if(index >0 && index <= this.size()) {
            Livre reference = livres[index - 1];
            Livre livre = new Livre(reference.getTitre(), reference.getAuteur(), reference.getNbrPages(), reference.getPrix());
            return livre;
        }else{
            System.out.println("index out of range");
            return new Livre();
        }
    }
    public Livre getLivre(String t , String a){
        Livre reference = null;
        for (Livre item : livres){
            if (item.getTitre() == t && item.getAuteur() == a){
                reference = new Livre(item.getTitre() , item.getAuteur() , item.getNbrPages() , item.getPrix());
            }else {
                reference = new Livre();
            }
        }
        return reference;
    }


    public void delete(int index){
        if(index > 0 && index <= this.size()){
            Livre reference = livres[index - 1];
            reference = null;
        }
        else{
            System.out.println("le livre n\'existe pas !");
        }

    }


}
