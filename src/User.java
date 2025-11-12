public class User {
    String name;     // Имя пользователя
    String login;    // Логин для входа
    String password; // Пароль

    public User(String name, String login, String password) {
        this.name = name;
        this.login = login;
        this.password = password;
    }

    @Override
    public String toString() {
        return name + " (" + login + ")";
    }
}
