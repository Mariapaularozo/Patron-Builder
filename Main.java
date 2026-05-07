public class Main {
    public static void main(String[] args) {


        Persona ana = new Builder("Ana")
                .edad(28)
                .ciudad("Medellín")
                .build();


        Persona carlos = new Builder("Carlos")
                .edad(35)
                .build();

        System.out.println(ana);
        System.out.println(carlos);
    }
}
