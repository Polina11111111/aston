package example.maven.bank.map;

public class Main {

    public static void main(String[] args) {

        MyHashMap<Integer, String> clients = new MyHashMap<>();

        clients.put(101, "Иван Иванов");
        clients.put(205, "Мария Петрова");
        clients.put(333, "Алексей Смирнов");

        System.out.println(clients.get(101)); // Иван Иванов
        System.out.println(clients.get(333)); // Алексей Смирнов

        clients.put(205, "Мария Соколова");
        System.out.println(clients.get(205)); // Мария Соколова

        clients.remove(101);
        System.out.println(clients.get(101)); // null

        System.out.println("Количество клиентов: " + clients.size());
    }
}

