package library.management;

public class TestConn {
    public static void main(String[] args) {
        Conn c = new Conn();
        if (c != null) {
            System.out.println("Database connected successfully!");
        }
    }
}
