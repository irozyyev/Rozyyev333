import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Database db = new Database();

    public static void main(String[] args) {
        db.loadDemoData(); // Загружаем демо данные администратора
        System.out.println("Добро пожаловать в калькулятор коммунальных услуг!");
        while (true) {
            System.out.println("1. Войти\n2. Зарегистрироваться\n0. Выход");
            System.out.print("> ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": login(); break;        // Вход
                case "2": register(); break;     // Регистрация
                case "0": System.exit(0);        // Выход
                default: System.out.println("Неверный выбор!");
            }
        }
    }

    // Метод регистрации нового пользователя
    static void register() {
        System.out.print("Введите имя: ");
        String name = sc.nextLine();
        System.out.print("Введите логин: ");
        String login = sc.nextLine();
        System.out.print("Введите пароль: ");
        String pass = sc.nextLine();
        db.users.add(new User(name, login, pass));
        System.out.println("Регистрация прошла успешно!");
    }

    // Метод входа пользователя
    static void login() {
        System.out.print("Логин: ");
        String login = sc.nextLine();
        System.out.print("Пароль: ");
        String pass = sc.nextLine();

        // Проверка логина и пароля
        for (User u : db.users) {
            if (u.login.equals(login) && u.password.equals(pass)) {
                if (u instanceof Admin) adminMenu((Admin) u); // Вход как админ
                else userMenu(u);                             // Вход как обычный пользователь
                return;
            }
        }
        System.out.println("Неверные данные!");
    }

    static void userMenu(User u) {
        while (true) {
            System.out.println("\n1. Рассчитать оплату\n2. История расчетов\n0. Выход");
            System.out.print("> ");
            String c = sc.nextLine();
            switch (c) {
                case "1": db.calculate(u); break; // Создание заказа (расчёт)
                case "2": db.showHistory(u); break; // Просмотр своих расчётов
                case "0": return;                    // Выход
                default: System.out.println("Ошибка!");
            }
        }
    }

    static void adminMenu(Admin a) {
        while (true) {
            System.out.println("\n--- Меню администратора ---");
            System.out.println("1. Просмотр пользователей");
            System.out.println("2. Изменить тарифы");
            System.out.println("3. Просмотреть все расчёты");
            System.out.println("0. Выход");
            System.out.print("> ");
            String c = sc.nextLine();
            switch (c) {
                case "1": db.showUsers(); break;       // Список всех пользователей
                case "2": db.changeRates(); break;     // Изменение тарифов
                case "3": db.showAllHistory(); break;  // Просмотр всех расчётов
                case "0": return;                       // Выход
                default: System.out.println("Ошибка!");
            }
        }
    }
}
