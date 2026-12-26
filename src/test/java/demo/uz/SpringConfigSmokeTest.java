package demo.uz;

import demo.uz.config.SpringConfig;
import demo.uz.controller.MainController;
import demo.uz.desktop.LibraryDesktopApp;
import demo.uz.repository.ConnectionRepository;
import demo.uz.repository.TakenBookRepository;
import demo.uz.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SpringConfigSmokeTest {
    @Test
    void discoversApplicationServicesWithoutOpeningDatabaseConnection() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class)) {
            assertNotNull(context.getBean(MainController.class));
            assertNotNull(context.getBean(LibraryDesktopApp.class));
            assertNotNull(context.getBean(ConnectionRepository.class));
            assertNotNull(context.getBean(BookService.class));
            assertNotNull(context.getBean(TakenBookRepository.class));
        }
    }
}