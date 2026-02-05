import java.util.*;

class Character {
    String name;
    boolean real;
    boolean male;
    boolean movie;
    boolean superpower;

    Character(String name, boolean real, boolean male, boolean movie, boolean superpower) {
        this.name = name;
        this.real = real;
        this.male = male;
        this.movie = movie;
        this.superpower = superpower;
    }
}

public class AkinatorLevel3 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Character> characters = new ArrayList<>();

        characters.add(new Character("Iron Man", false, true, true, true));
        characters.add(new Character("Doraemon", false, true, true, false));
        characters.add(new Character("Virat Kohli", true, true, false, false));

        System.out.println("Think of a character. Answer yes/no");

        askAndFilter(characters, "Is the character real?", "real");
        askAndFilter(characters, "Is the character male?", "male");
        askAndFilter(characters, "Does the character appear in movies?", "movie");
        askAndFilter(characters, "Does the character have superpowers?", "superpower");

        if (characters.size() == 1) {
            Character guess = characters.get(0);
            System.out.print("Are you thinking of " + guess.name + "? ");
            String ans = sc.next().toLowerCase();

            if (ans.equals("yes")) {
                System.out.println("🎉 Yay! I guessed it right.");
            } else {
                learnNewCharacter(characters);
            }
        } else {
            System.out.println("🤔 I couldn't guess correctly.");
            learnNewCharacter(characters);
        }

        sc.close();
    }

    static void askAndFilter(ArrayList<Character> list, String question, String attr) {
        System.out.print(question + " ");
        boolean answer = sc.next().equalsIgnoreCase("yes");

        Iterator<Character> it = list.iterator();
        while (it.hasNext()) {
            Character c = it.next();
            boolean value = false;

            switch (attr) {
                case "real" -> value = c.real;
                case "male" -> value = c.male;
                case "movie" -> value = c.movie;
                case "superpower" -> value = c.superpower;
                default -> {
                }
            }

            if (value != answer) it.remove();
        }
    }

    static void learnNewCharacter(ArrayList<Character> list) {
        System.out.print("Who were you thinking of? ");
        sc.nextLine(); // clear buffer
        String name = sc.nextLine();

        boolean real = askBoolean("Is the character real?");
        boolean male = askBoolean("Is the character male?");
        boolean movie = askBoolean("Does the character appear in movies?");
        boolean power = askBoolean("Does the character have superpowers?");

        list.add(new Character(name, real, male, movie, power));

        System.out.println("🧠 Got it! I'll remember this character next time.");
    }

    static boolean askBoolean(String q) {
        System.out.print(q + " ");
        return sc.next().equalsIgnoreCase("yes");
    }
}
