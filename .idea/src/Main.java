public class Main {
    public static void main(String[] args) {
        Restaurant r1 = new Restaurant("Cafe", "Main St 1");
        Restaurant r2 = new Restaurant("Grill", "Park Ave 2");

        MenuItem d1 = new MenuItem("Pizza", "10$");
        MenuItem d2 = new MenuItem("Soup", "7$");

        String person1 = "Ali";
        String person2 = "Dana";

        Order o1 = new Order(person1, d1.getName());
        Order o2 = new Order(person2, d2.getName());

        // Меняем данные уже созданных объектов через сеттеры
        d1.setPrice("12$");
        r2.setAddress("Astana Ave 15");
        o2.setCustomer("Amina");

        r1.printInfo();
        r2.printInfo();
        d1.printInfo();
        d2.printInfo();
        o1.printInfo();
        o2.printInfo();

        System.out.println("Same restaurant: " + r1.getName().equals(r2.getName()));
        System.out.println("Same address: " + r1.getAddress().equals(r2.getAddress()));
        System.out.println("Same dish: " + d1.getName().equals(d2.getName()));
        System.out.println("Same price: " + d1.getPrice().equals(d2.getPrice()));
        System.out.println("Same customer: " + o1.getCustomer().equals(o2.getCustomer()));
    }
}
