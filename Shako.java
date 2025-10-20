public class Shako {
    public static void main(String[] args) {
        Service service = new Service();

        // Создаём Роналду с разной профессией прямо в конструкторе
        Famous_People p1 = new Famous_People("Cristiano Ronaldo", 40, "Portugal", "футболистом");
        Famous_People p2 = new Famous_People("LeBron James", 40, "USA", "баскетболистом");
        Famous_People p3 = new Famous_People("Mike Tyson", 58, "USA", "боксером");

        // Проверка профессий сразу после создания
        service.checkProfession(p1); 
        service.checkProfession(p2); 
        service.checkProfession(p3); 
    }
}

class Famous_People {
    private String name;
    private int age;
    private String country;
    private String profession;

    public Famous_People(String name, int age, String country, String profession) {
        this.name = name;
        this.age = age;
        this.country = country;
        this.profession = profession;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCountry() { return country; }
    public String getProfession() { return profession; }
}

class Service {
    public void checkProfession(Famous_People person) {
        String name = person.getName().toLowerCase();
        String profession = person.getProfession().toLowerCase();
        boolean isCorrect = false;

        if (name.equals("cristiano ronaldo") && profession.equals("футболистом")) {
            isCorrect = true;
        } else if (name.equals("lebron james") && profession.equals("баскетболистом")) {
            isCorrect = true;
        } else if (name.equals("mike tyson") && profession.equals("боксером")) {
            isCorrect = true;
        } else {
            System.out.println(person.getName() + " : Ошибка");
            return;
        }

        if (isCorrect) {
            System.out.println(person.getName() + " действительно является " + person.getProfession() + ".");
        } else {
            System.out.println(person.getName() + " не является " + person.getProfession() + "!");
        }
    }
}