

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class)) {
            context.getBean(MainController.class).start();
        } catch (RuntimeException e) {
            System.err.println("Dastur ishga tushmadi. PostgreSQL ulanish sozlamalarini (DB_URL, DB_USERNAME, DB_PASSWORD) tekshiring.");
            System.err.println(e.getMessage());
        }

    }
}

