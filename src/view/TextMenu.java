package view;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//mapează cheia ("1" → RunExample, "0" → Exit)
public class TextMenu {
    private final Map<String, Command> commands = new HashMap<>();

    public void addCommand(Command c) {
        commands.put(c.getKey(), c);
    }

    private void printMenu() {
        for (Command c : commands.values())
            System.out.println(c.getKey() + " : " + c.getDescription());
    }

    public void show() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Input option: ");
            String key = scanner.nextLine();
            Command com = commands.get(key);
            if (com == null) {
                System.out.println("Invalid option!");
                continue;
            }
            com.execute();
        }
    }
}
