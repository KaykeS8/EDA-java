import structures.Vetor;

public class Application {
    public static void main(String[] args) {
        Vetor vetor = new Vetor(4);
        try {
            vetor.add("kayke");
            vetor.add("Julia");
            vetor.add("Raul");
            vetor.add("Laura");
            vetor.add("Amanda");
            vetor.add("Linux");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }
}
