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
        return "Player{id=" + id + ", name='" + name + "', level=" + level + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Player player = (Player) obj;
        return id == player.id && level == player.level && name.equals(player.name);
    }
}

class PlayerNode {
    private Player player;
    private PlayerNode next;

    public PlayerNode(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public PlayerNode getNext() {
        return next;
    }

    public void setNext(PlayerNode next) {
        this.next = next;
    }
}

class PlayerLinkedList {
    private PlayerNode head;
    private int size;

    public PlayerLinkedList() {
        this.size = 0;
    }

    public void addToFront(Player player) {
        PlayerNode playerNode = new PlayerNode(player);
        playerNode.setNext(head);
        head = playerNode;
        size++;
    }

    public void removeFirst() {
        if (head != null) {
            head = head.getNext();
            size--;
        }
    }

    public boolean contains(Player player) {
        PlayerNode current = head;
        while (current != null) {
            if (current.getPlayer().equals(player)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public int indexOf(Player player) {
        PlayerNode current = head;
        int index = 0;
        while (current != null) {
            if (current.getPlayer().equals(player)) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }

    public int getSize() {
        return size;
    }

    public void printList() {
        PlayerNode current = head;
        System.out.print("HEAD -> ");
        while (current != null) {
            System.out.print(current.getPlayer());
            System.out.print(" -> ");
            current = current.getNext();
        }
        System.out.println("null");
    }
}

class DoublyPlayerNode {
    private Player player;
    private DoublyPlayerNode next;
    private DoublyPlayerNode previous;

    public DoublyPlayerNode(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public DoublyPlayerNode getNext() {
        return next;
    }

    public void setNext(DoublyPlayerNode next) {
        this.next = next;
    }

    public DoublyPlayerNode getPrevious() {
        return previous;
    }

    public void setPrevious(DoublyPlayerNode previous) {
        this.previous = previous;
    }
}

class DoublyPlayerLinkedList {
    private DoublyPlayerNode head;
    private DoublyPlayerNode tail;
    private int size;

    public DoublyPlayerLinkedList() {
        this.size = 0;
    }

    public void addToFront(Player player) {
        DoublyPlayerNode newNode = new DoublyPlayerNode(player);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        }
        size++;
    }

    public void addToEnd(Player player) {
        DoublyPlayerNode newNode = new DoublyPlayerNode(player);

        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
        }
        size++;
    }

    public void removeFirst() {
        if (head != null) {
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                head = head.getNext();
                head.setPrevious(null);
            }
            size--;
        }
    }

    public void removeLast() {
        if (tail != null) {
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                tail = tail.getPrevious();
                tail.setNext(null);
            }
            size--;
        }
    }

    public boolean contains(Player player) {
        DoublyPlayerNode current = head;
        while (current != null) {
            if (current.getPlayer().equals(player)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public int indexOf(Player player) {
        DoublyPlayerNode current = head;
        int index = 0;
        while (current != null) {
            if (current.getPlayer().equals(player)) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }

    public int getSize() {
        return size;
    }

    public void printList() {
        DoublyPlayerNode current = head;
        System.out.print("HEAD -> ");
        while (current != null) {
            System.out.print(current.getPlayer());
            System.out.print(" <=> ");
            current = current.getNext();
        }
        System.out.println("null");
    }

    public void printListReverse() {
        DoublyPlayerNode current = tail;
        System.out.print("TAIL -> ");
        while (current != null) {
            System.out.print(current.getPlayer());
            System.out.print(" <=> ");
            current = current.getPrevious();
        }
        System.out.println("null");
    }
}

public class Quiz_2 {
    public static void main(String[] args) {
        Player asuna = new Player(1, "Asuna", 100);
        Player lethalBacon = new Player(2, "LethalBacon", 205);
        Player hpDeskjet = new Player(3, "HPDeskjet", 34);
        Player heathcliff = new Player(4, "Heathcliff", 500);

        System.out.println("=== Singly Linked List ===");
        PlayerLinkedList singlyList = new PlayerLinkedList();
        singlyList.addToFront(asuna);
        singlyList.addToFront(lethalBacon);
        singlyList.addToFront(hpDeskjet);

        System.out.print("Original list: ");
        singlyList.printList();
        System.out.println("Size: " + singlyList.getSize());

        singlyList.removeFirst();
        System.out.print("After removeFirst(): ");
        singlyList.printList();
        System.out.println("Size: " + singlyList.getSize());

        System.out.println("Contains Asuna? " + singlyList.contains(asuna));
        System.out.println("Index of LethalBacon: " + singlyList.indexOf(lethalBacon));

        System.out.println("\n=== Doubly Linked List (Bonus) ===");
        DoublyPlayerLinkedList doublyList = new DoublyPlayerLinkedList();
        doublyList.addToFront(asuna);
        doublyList.addToFront(lethalBacon);
        doublyList.addToFront(hpDeskjet);
        doublyList.addToFront(heathcliff);

        System.out.print("Forward: ");
        doublyList.printList();
        System.out.print("Reverse: ");
        doublyList.printListReverse();
        System.out.println("Size: " + doublyList.getSize());

        System.out.println("\nAfter removeFirst() in Doubly Linked List:");
        doublyList.removeFirst();
        doublyList.printList();
        System.out.println("Size: " + doublyList.getSize());
    }
}

