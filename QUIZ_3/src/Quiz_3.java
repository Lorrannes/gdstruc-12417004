import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;

class Player {
    private int id;
    private String name;
    private int level;

    public Player(int id, String name, int level) {
        this.id = id;
        this.name = name;
        this.level = level;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    @Override
    public String toString() {
        return name + " (Lvl " + level + ")";
    }
}

class ArrayQueue {
    private Player[] queue;
    private int front;
    private int back;

    public ArrayQueue(int capacity) {
        queue = new Player[capacity];
    }

    public void add(Player player) {
        if (back == queue.length) {
            Player[] newArray = new Player[queue.length * 2];
            System.arraycopy(queue, 0, newArray, 0, queue.length);
            queue = newArray;
        }

        queue[back] = player;
        back++;
    }

    public Player remove() {
        if (size() == 0) {
            throw new NoSuchElementException();
        }

        Player removedPlayer = queue[front];
        queue[front] = null;
        front++;

        if (size() == 0) {
            front = 0;
            back = 0;
        }

        return removedPlayer;
    }

    public Player peek() {
        if (size() == 0) {
            throw new NoSuchElementException();
        }

        return queue[front];
    }

    public int size() {
        return back - front;
    }

    public void printQueue() {
        for (int i = front; i < back; i++) System.out.println(queue[i]);
    }
}

public class Quiz_3 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        ArrayQueue matchmakingQueue = new ArrayQueue(20);

        String[] playerNames = {"Asuna", "LethalBacon", "HPDeskjet", "Heathcliff", "SubRosa",
                "Blue", "Sinatra", "Wardell", "TenZ", "Scream",
                "Simple", "Zywoo", "Niko", "Elige", "Twistzz",
                "Ropz", "S1mple", "Dev1ce", "Fallen", "Coldzera"};

        int gameCount = 0;
        int turnCount = 1;

        System.out.println("=== MATCHMAKING SIMULATION ===");
        System.out.println("Press Enter to process each turn...");

        while (gameCount < 10) {
            System.out.println("\n--- Turn " + turnCount + " ---");

            int playersQueuing = random.nextInt(7) + 1;
            System.out.println(playersQueuing + " player(s) joined the queue");

            for (int i = 0; i < playersQueuing; i++) {
                int randomId = random.nextInt(1000) + 1;
                String randomName = playerNames[random.nextInt(playerNames.length)];
                int randomLevel = random.nextInt(100) + 1;

                Player newPlayer = new Player(randomId, randomName, randomLevel);
                matchmakingQueue.add(newPlayer);
                System.out.println("  " + newPlayer + " joined the queue");
            }

            System.out.println("Total players in queue: " + matchmakingQueue.size());

            if (matchmakingQueue.size() >= 5) {
                gameCount++;
                System.out.println("\n🎮 GAME " + gameCount + " STARTED! 🎮");
                System.out.println("Players in this game:");

                for (int i = 0; i < 5; i++) {
                    Player playerInGame = matchmakingQueue.remove();
                    System.out.println("  " + (i+1) + ". " + playerInGame);
                }

                System.out.println("Remaining players in queue: " + matchmakingQueue.size());
            }

            if (gameCount < 10) {
                scanner.nextLine();
            }

            turnCount++;
        }

        System.out.println("\n=== SIMULATION COMPLETE ===");
        System.out.println("Successfully created " + gameCount + " games!");
    }
}

