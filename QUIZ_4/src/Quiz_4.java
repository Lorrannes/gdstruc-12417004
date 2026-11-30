class Player {
    private int id;
    private String username;
    private int level;

    public Player(int id, String username, int level) {
        this.id = id;
        this.username = username;
        this.level = level;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getLevel() {
        return level;
    }

    @Override
    public String toString() {
        return "Player{id=" + id + ", username='" + username + "', level=" + level + "}";
    }
}

class StoredPlayer {
    public String key;
    public Player value;

    public StoredPlayer(String key, Player value) {
        this.key = key;
        this.value = value;
    }
}

class SimpleHashTable {
    private StoredPlayer[] hashTable;

    public SimpleHashTable() {
        hashTable = new StoredPlayer[10];
    }

    private int hashKey(String key) {
        return key.length() % hashTable.length;
    }

    private boolean isOccupied(int index) {
        return hashTable[index] != null;
    }

    private int findKey(String key) {
        int hashedKey = hashKey(key);

        if (hashTable[hashedKey] != null && hashTable[hashedKey].key.equals(key)) {
            return hashedKey;
        }

        int stopIndex = hashedKey;
        if (hashedKey == hashTable.length - 1) {
            hashedKey = 0;
        } else {
            hashedKey++;
        }

        while (hashedKey != stopIndex && hashTable[hashedKey] != null && !hashTable[hashedKey].key.equals(key)) {
            hashedKey = (hashedKey + 1) % hashTable.length;
        }

        if (hashTable[hashedKey] != null && hashTable[hashedKey].key.equals(key)) {
            return hashedKey;
        } else {
            return -1;
        }
    }

    public void put(String key, Player player) {
        int hashedKey = hashKey(key);

        if (isOccupied(hashedKey)) {
            int stopIndex = hashedKey;
            if (hashedKey == hashTable.length - 1) {
                hashedKey = 0;
            } else {
                hashedKey++;
            }

            while (hashedKey != stopIndex && isOccupied(hashedKey)) {
                hashedKey = (hashedKey + 1) % hashTable.length;
            }
        }

        if (isOccupied(hashedKey)) {
            System.out.println("Element at position " + hashedKey + " already occupied");
        } else {
            hashTable[hashedKey] = new StoredPlayer(key, player);
        }
    }

    public Player get(String key) {
        int hashedKey = findKey(key);

        if (hashedKey == -1) {
            return null;
        }

        return hashTable[hashedKey].value;
    }

    public Player remove(String key) {
        int hashedKey = findKey(key);

        if (hashedKey == -1) {
            return null;
        }

        Player removedPlayer = hashTable[hashedKey].value;
        hashTable[hashedKey] = null;

        rehash();

        return removedPlayer;
    }

    private void rehash() {
        StoredPlayer[] oldTable = hashTable;
        hashTable = new StoredPlayer[oldTable.length];

        for (StoredPlayer storedPlayer : oldTable) {
            if (storedPlayer != null) {
                put(storedPlayer.key, storedPlayer.value);
            }
        }
    }

    public void printHashTable() {
        for (int i = 0; i < hashTable.length; i++) {
            if (hashTable[i] == null) {
                System.out.println("Element " + i + ": empty");
            } else {
                System.out.println("Element " + i + ": " + hashTable[i].value);
            }
        }
    }
}

public class Quiz_4 {
    public static void main(String[] args) {
        SimpleHashTable hashTable = new SimpleHashTable();

        Player blue = new Player(1, "blue", 100);
        Player wardell = new Player(2, "tsm_wardell", 205);
        Player deadlyJimmy = new Player(3, "deadlyjimmy", 75);
        Player subrosa = new Player(4, "subrosa", 120);
        Player annie = new Player(5, "c9_annie", 593);
        Player sinatra = new Player(6, "sinatra", 85);
        Player scream = new Player(7, "scream", 210);

        System.out.println("=== Adding players to hash table ===");
        hashTable.put(blue.getUsername(), blue);
        hashTable.put(wardell.getUsername(), wardell);
        hashTable.put(deadlyJimmy.getUsername(), deadlyJimmy);
        hashTable.put(subrosa.getUsername(), subrosa);
        hashTable.put(annie.getUsername(), annie);
        hashTable.put(sinatra.getUsername(), sinatra);
        hashTable.put(scream.getUsername(), scream);

        System.out.println("\n=== Hash table after adding all players ===");
        hashTable.printHashTable();

        System.out.println("\n=== Testing get() function ===");
        System.out.println("Getting 'subrosa': " + hashTable.get("subrosa"));
        System.out.println("Getting 'blue': " + hashTable.get("blue"));
        System.out.println("Getting 'tsm_wardell': " + hashTable.get("tsm_wardell"));

        System.out.println("\n=== Testing remove() function ===");
        System.out.println("Removing 'subrosa': " + hashTable.remove("subrosa"));
        System.out.println("Removing 'tsm_wardell': " + hashTable.remove("tsm_wardell"));

        System.out.println("\n=== Hash table after removals ===");
        hashTable.printHashTable();

        System.out.println("\n=== Testing get() after removals ===");
        System.out.println("Getting 'subrosa' (should be null): " + hashTable.get("subrosa"));
        System.out.println("Getting 'deadlyjimmy' (should still exist): " + hashTable.get("deadlyjimmy"));

        System.out.println("\n=== Adding new player after removals ===");
        Player newPlayer = new Player(8, "newplayer", 50);
        hashTable.put(newPlayer.getUsername(), newPlayer);

        System.out.println("\n=== Final hash table ===");
        hashTable.printHashTable();
    }
}
