package ASimulatorSystem;

public class TestConnection {

    public static void main(String[] args) {

        Conn conn = new Conn();

        if (conn.c != null) {
            System.out.println("Database Connected Successfully!");
        } else {
            System.out.println("Database Connection Failed!");
        }

    }
}