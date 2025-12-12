public class Date {

private int jour, mois, annee;
public Date(int j, int m, int a) {
jour = j ; mois =m ; annee = a ;

}
public void setDate(int j, int m, int a) {
jour = j ; mois =m ; annee = a ;

}
public String toString(){

return jour+"/"+mois+"/"+annee ;

}

}