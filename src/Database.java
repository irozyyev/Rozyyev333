import java.util.*;

public class Database {
    List<User> users = new ArrayList<>();           // Список пользователей
    List<Calculation> history = new ArrayList<>();  // История всех расчётов
    Service service = new Service();                // Тарифы
    Scanner sc = new Scanner(System.in);

    // Загружаем демо данные админа
    void loadDemoData() {
        users.add(new Admin("Admin", "admin", "1234"));
    }

    // Метод расчета оплаты
    void calculate(User u) {
        System.out.print("Расход воды (м³): ");
        double w = sc.nextDouble();
        System.out.print("Расход газа (м³): ");
        double g = sc.nextDouble();
        System.out.print("Расход света (кВт·ч): ");
        double l = sc.nextDouble();
        sc.nextLine(); // Очистка буфера

        double total = w * service.waterRate + g * service.gasRate + l * service.lightRate;
        Calculation c = new Calculation(u, w, g, l, total);
        history.add(c); // Сохраняем расчёт в историю
        System.out.println("Сумма к оплате: " + total + " тг");
    }

    void showHistory(User u) {
        for (Calculation c : history)
            if (c.user.equals(u))
                System.out.println(c);
    }

    void showAllHistory() {
        for (Calculation c : history)
            System.out.println(c);
    }

    void showUsers() {
        for (User u : users)
            System.out.println(u);
    }

    void changeRates() {
        System.out.print("Новый тариф за воду: ");
        service.waterRate = sc.nextDouble();
        System.out.print("Новый тариф за газ: ");
        service.gasRate = sc.nextDouble();
        System.out.print("Новый тариф за свет: ");
        service.lightRate = sc.nextDouble();
        sc.nextLine(); // Очистка буфера
        System.out.println("Тарифы обновлены!");
    }
}











