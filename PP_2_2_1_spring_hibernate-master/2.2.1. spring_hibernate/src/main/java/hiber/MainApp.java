package hiber;

import hiber.config.AppConfig;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;


public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);

        try {
            userService.addUserWithCar("Иван", "Иванов", "ivan@mail.ru", "ВАЗ", 2109);
            userService.addUserWithCar("Петр", "Петров", "petr@mail.ru", "ВАЗ", 21099);
            userService.addUserWithCar("Анна", "Аннова", "anna@mail.ru", "УАЗ Patriot", 21028);
            userService.addUserWithCar("Мария", "Мариева", "maria@mail.ru", "Осел", 3);

            List<User> users = userService.listUsers();
            users.forEach(System.out::println);
            User seek = userService.getUserByCarModelAndSeries("ВАЗ", 2109);
            if (seek != null) {
                System.out.println("Найден пользоваель " + seek);
            } else {
                System.out.println("Пользователь не найден");
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        } finally {
            context.close();
        }
    }
}