import org.example.personajes.*;

public class Main {
    public static void main(String[] args) {
        try{
            Jugador j1 = new Guerrero("Isahel", 2, 3);
            Jugador j2 = new Mago("Isahel", 3, 5);
            Jugador j3 = new Arquero("Haweke", 5, 2, 10);
            Equipo eq1 = new Equipo();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
}