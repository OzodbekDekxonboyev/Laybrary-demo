package demo.uz;

import demo.uz.config.SpringConfig;
import demo.uz.desktop.LibraryDesktopApp;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = null;
        try {
            context = new AnnotationConfigApplicationContext(SpringConfig.class);
            LibraryDesktopApp app = context.getBean(LibraryDesktopApp.class);
            app.initialize();
            AnnotationConfigApplicationContext applicationContext = context;
            SwingUtilities.invokeLater(() -> app.show(applicationContext::close));
        } catch (RuntimeException e) {
            if (context != null) {
                context.close();
            }
            String message = "Dastur ishga tushmadi. PostgreSQL sozlamalarini (DB_URL, DB_USERNAME, DB_PASSWORD) tekshiring.\n"
                    + e.getMessage();
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null, message,
                    "Ishga tushirish xatosi", JOptionPane.ERROR_MESSAGE));
        }
    }
}

