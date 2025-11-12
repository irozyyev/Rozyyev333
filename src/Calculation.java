public class Calculation {
    User user;       // Пользователь
    double water;    // Расход воды
    double gas;      // Расход газа
    double light;    // Расход электроэнергии
    double total;    // Общая сумма к оплате

    public Calculation(User user, double water, double gas, double light, double total) {
        this.user = user;
        this.water = water;
        this.gas = gas;
        this.light = light;
        this.total = total;
    }

    @Override
    public String toString() {
        return user.name + ": вода=" + water + ", газ=" + gas +
                ", свет=" + light + ", сумма=" + total + " тг";
    }
}










