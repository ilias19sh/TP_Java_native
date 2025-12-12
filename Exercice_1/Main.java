public class Main {
    public static void main(String[] args) {

        Date d1 = new Date(15, 3, 2025);
        System.out.println("Date : " + d1);

        DateEvenement de1 = new DateEvenement(1, 1, 2024, "Nouvel An");
        System.out.println("Date événement : " + de1);

        de1.setDateEvenement(25, 12, 2024, "Noël");
        System.out.println("Date événement modifiée : " + de1);
    }
}
