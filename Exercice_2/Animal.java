public class Animal {

    protected int nbpattes;

    public Animal(int nbpattes) {
        this.nbpattes = nbpattes;
    }

    public String toString() {
        return "Nombre de pattes : " + nbpattes;
    }

    public void affiche() {
        System.out.println("Nombre de pattes : " + nbpattes);
    }
}
