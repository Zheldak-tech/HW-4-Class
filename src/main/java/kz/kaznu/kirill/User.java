package kz.kaznu.kirill;

public class User {
    private String name;
    private String family;
    private String otchestvo;
    private int yearBirth;
    private String email;

    public User(String name, String family, String otchestvo, int yearBirth, String email) {
        this.name = name;
        this.family = family;
        this.otchestvo = otchestvo;
        this.yearBirth = yearBirth;
        this.email = email;
    }
    public void info() {
        System.out.println(name + " " + family + " " + otchestvo + " "+ yearBirth + " " + email);
        System.out.println();
    }
    public int getYearBirth() {
        return yearBirth;
    }
}

