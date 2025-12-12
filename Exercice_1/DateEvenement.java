public class DateEvenement extends Date {

    private String event;

    public DateEvenement(int j, int m, int a, String e) {
        super(j, m, a);  
        event = e;
    }

    public void setDateEvenement(int j, int m, int a, String e) {
        super.setDate(j, m, a);
        event = e;
    }

    public String toString() {
        return super.toString() + " -> " + event;
    }
}
