import java.util.Random;
import java.util.Scanner;

class Card {
    private String name;

    public Card(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}

class CardStack {
    private CardNode top;
    private int size;

    public CardStack() {
        top = null;
        size = 0;
    }

    private class CardNode {
        private Card card;
        private CardNode next;

        public CardNode(Card card) {
            this.card = card;
        }
    }

    public void push(Card card) {
        CardNode newNode = new CardNode(card);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public Card pop() {
        if (isEmpty()) {
            return null;
        }
        Card poppedCard = top.card;
        top = top.next;
        size--;
        return poppedCard;
    }

    public Card peek() {
        if (isEmpty()) {
            return null;
        }
        return top.card;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void printStack() {
        if (isEmpty()) {
            System.out.println("[Empty]");
            return;
        }
        CardNode current = top;
        while (current != null) {
            System.out.print("[" + current.card.getName() + "] ");
            current = current.next;
        }
        System.out.println();
    }
}

public class MidtermExam {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        CardStack playerDeck = new CardStack();
        CardStack discardPile = new CardStack();
        CardStack hand = new CardStack();

        String[] cardNames = {"Ace of Spades", "King of Hearts", "Queen of Diamonds", "Jack of Clubs", "Joker"};

        for (int i = 0; i < 30; i++) {
            String randomName = cardNames[random.nextInt(cardNames.length)];
            playerDeck.push(new Card(randomName));
        }

        System.out.println("=== WELCOME TO THE CARD GAME ===");
        System.out.println("Press Enter to start a turn...");
        scanner.nextLine();

        int round = 1;

        while (!playerDeck.isEmpty()) {
            System.out.println("\n--- ROUND " + round + " ---");

            int command = random.nextInt(3) + 1;
            int x = random.nextInt(5) + 1;

            if (command == 1) {
                System.out.println("COMMAND: Draw " + x + " card(s) from the deck.");
                for (int i = 0; i < x; i++) {
                    if (!playerDeck.isEmpty()) {
                        Card drawn = playerDeck.pop();
                        hand.push(drawn);
                        System.out.println("  -> Drew: " + drawn.getName());
                    } else {
                        System.out.println("  -> Deck is empty! Cannot draw more.");
                        break;
                    }
                }
            } else if (command == 2) {
                System.out.println("COMMAND: Discard " + x + " card(s) from your hand.");
                for (int i = 0; i < x; i++) {
                    if (!hand.isEmpty()) {
                        Card discarded = hand.pop();
                        discardPile.push(discarded);
                        System.out.println("  -> Discarded: " + discarded.getName());
                    } else {
                        System.out.println("  -> Hand is empty! Cannot discard.");
                        break;
                    }
                }
            } else {
                System.out.println("COMMAND: Get " + x + " card(s) from the discarded pile.");
                for (int i = 0; i < x; i++) {
                    if (!discardPile.isEmpty()) {
                        Card retrieved = discardPile.pop();
                        hand.push(retrieved);
                        System.out.println("  -> Retrieved from discard: " + retrieved.getName());
                    } else {
                        System.out.println("  -> Discard pile is empty! Cannot retrieve.");
                        break;
                    }
                }
            }

            System.out.println("\n[STATUS]");
            System.out.print("Player Hand: ");
            hand.printStack();
            System.out.println("Remaining Player Deck: " + playerDeck.size());
            System.out.println("Discarded Pile: " + discardPile.size());

            round++;

            if (!playerDeck.isEmpty()) {
                System.out.println("\nPress Enter for the next turn...");
                scanner.nextLine();
            }
        }

        System.out.println("\n=== GAME OVER ===");
        System.out.println("The player deck has been emptied.");
        System.out.println("Final Hand Size: " + hand.size());
        System.out.println("Total Discarded: " + discardPile.size());

        scanner.close();
    }
}