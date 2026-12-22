package presentation.console;

import application.facade.StudyCenterFacade;
import domain.model.Course;
import java.util.*;

public record ConsoleApp(StudyCenterFacade service, String email) {
    private void show(List<Course> courses) {
        if (courses.isEmpty()) System.out.println("План пуст");
        for (Course c : courses) System.out.println(c.id() + ". " + c.title());
    }

    public void run() {
        var input = new Scanner(System.in);
        show(service.all());
        while (true) {
            System.out.println("Номер курса / p - план / q - выход");
            if (!input.hasNextLine()) return;
            String line = input.nextLine().trim();
            if (line.equals("q")) return;
            try {
                if (!line.equals("p")) {
                    service.add(email, Integer.parseInt(line));
                    System.out.println("Курс добавлен");
                }
                show(service.plan(email));
            } catch (NumberFormatException e) {
                System.out.println("Введите целый номер курса");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
