package kz.kaznu.kirill;

public class MainApp {
    public static void main(String[] args) {
        User[] users = new User[10];
        users[0] = new User("Кирилл", "Желдак", "Владимирович", 2005, "zeldakkirill@gmail.com");
        users[1] = new User("Альберт", "Эйнштейн", "Эйнштейнович", 1879, "e=mc2@.com");
        users[2] = new User("Юрий", "Гагарин", "Алексеевич", 1961, "v-cosmose@.com");
        users[3] = new User("Мариэла", "Лунд", "Розен", 1191, "set@time_beauty.com");
        users[4] = new User("Нэйт", "Сильвер", "Аурумович", 2082, "hacker@notjava.com");
        users[5] = new User("Ноа", "Ольгенде", "Рапа-Нуи", 1852, "merrymary@island.com");
        users[6] = new User("Джидогга", "Голдблюм", "Риттона", 3507, "knowfulleverything@com");
        users[7] = new User("Кимансианэль", "Хаген", "дель Санчез", 2008, "Likino-mikino@com");
        users[8] = new User("А.", "Ивлер", "_", 1970, "absolute@sinema.com");
        users[9] = new User("Ирия", "Белочка", "Беляевна", 2000, "READ@Nice.com");

        int curyear = 2025;
        for (User user : users) {
            int age = curyear - user.getYearBirth();
            if (age > 40) {
                user.info();
            }
        }
    }
}