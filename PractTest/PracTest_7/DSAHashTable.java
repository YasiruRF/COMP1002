public class DSAHashTable {
    private DSAHashEntry[] hashArray;
    private int count;
    private static final int MAX_STEP = 5;

    public DSAHashTable(int tableSize) {
        int actualSize = nextPrime(tableSize);
        hashArray = new DSAHashEntry[actualSize];
        count = 0;

        for (int i = 0; i < actualSize; i++) {
            hashArray[i] = new DSAHashEntry();
        }
    }

    public void put(String inKey, Object inValue) {
        // Call the private insertion logic
        insert(inKey, inValue);

        // Check if we need to resize AFTER the insertion
        if (getLoadFactor() >= 0.7) {
            resize(hashArray.length * 2);
        }
    }

    // Private helper for insertion without resize check
    private void insert(String inKey, Object inValue) {
        int hashIdx = hash(inKey);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;

        // Find an empty slot or existing key using double hashing
        while (!found && !giveUp) {
            if (hashArray[hashIdx].getState() == 0 || hashArray[hashIdx].getState() == -1) {
                // Empty slot found
                hashArray[hashIdx].setKey(inKey);
                hashArray[hashIdx].setValue(inValue);
                hashArray[hashIdx].setState(1);
                count++;
                found = true;
            } else if (hashArray[hashIdx].getKey().equals(inKey)) {
                // Key already exists, update value
                hashArray[hashIdx].setValue(inValue);
                found = true;
            } else {
                // Collision - use double hashing
                hashIdx = (hashIdx + stepHash(inKey)) % hashArray.length;
                if (hashIdx == origIdx) {
                    giveUp = true;
                }
            }
        }
    }

    // Get method - retrieve value by key
    public Object get(String inKey) {
        int hashIdx = hash(inKey);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;
        Object retValue = null;

        while (!found && !giveUp) {
            if (hashArray[hashIdx].getState() == 0) {
                // Never used - key doesn't exist
                giveUp = true;
            } else if (hashArray[hashIdx].getKey().equals(inKey)) {
                // Key found
                found = true;
                retValue = hashArray[hashIdx].getValue();
            } else {
                // Keep probing
                hashIdx = (hashIdx + stepHash(inKey)) % hashArray.length;
                if (hashIdx == origIdx) {
                    giveUp = true;
                }
            }
        }

        if (!found) {
            throw new IllegalArgumentException("Key not found: " + inKey);
        }

        return retValue;
    }

    // Check if key exists
    public boolean hasKey(String inKey) {
        try {
            get(inKey);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Remove method
    public void remove(String inKey) {
        int hashIdx = hash(inKey);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;

        while (!found && !giveUp) {
            if (hashArray[hashIdx].getState() == 0) {
                giveUp = true;
            } else if (hashArray[hashIdx].getKey().equals(inKey)) {
                found = true;
                hashArray[hashIdx].setState(-1); // Mark as formerly used
                count--;
            } else {
                hashIdx = (hashIdx + stepHash(inKey)) % hashArray.length;
                if (hashIdx == origIdx) {
                    giveUp = true;
                }
            }
        }

        if (!found) {
            throw new IllegalArgumentException("Key not found: " + inKey);
        }

        // Check if we need to resize down
        if (getLoadFactor() < 0.3) {
            resize(hashArray.length / 2);
        }
    }

    // Get load factor
    public double getLoadFactor() {
        return (double) count / hashArray.length;
    }

    // Get count
    public int getCount() {
        return count;
    }

    // Export to CSV
    public void export(String filename) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(filename)) {
            for (int i = 0; i < hashArray.length; i++) {
                if (hashArray[i].getState() == 1) {
                    writer.println(hashArray[i].getKey() + "," + hashArray[i].getValue());
                }
            }
            System.out.println("Hash table exported to " + filename);
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Hash function
    private int hash(String key) {
        int hashIdx = 0;
        for (int i = 0; i < key.length(); i++) {
            hashIdx = (31 * hashIdx) + key.charAt(i);
        }
        return Math.abs(hashIdx % hashArray.length);
    }

    // Secondary hash function for double hashing
    private int stepHash(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash += key.charAt(i);
        }
        return MAX_STEP - (Math.abs(hash) % MAX_STEP);
    }

    // Resize the hash table
    private void resize(int newSize) {
        int actualSize = nextPrime(newSize);
        DSAHashEntry[] oldArray = hashArray;

        // Create new array
        hashArray = new DSAHashEntry[actualSize];
        for (int i = 0; i < actualSize; i++) {
            hashArray[i] = new DSAHashEntry();
        }

        // Reset count and re-insert all entries
        count = 0;
        for (int i = 0; i < oldArray.length; i++) {
            if (oldArray[i].getState() == 1) {
                // Use the private insert method to avoid recursive resize checks
                insert(oldArray[i].getKey(), oldArray[i].getValue());
            }
        }

        System.out.println("Hash table resized to " + actualSize);
    }

    // Find next prime number
    private int nextPrime(int startVal) {
        int primeVal = startVal;

        if (primeVal <= 2) {
            return 2;
        } else if (primeVal % 2 == 0) {
            primeVal++;
        }

        boolean isPrime = false;

        while (!isPrime) {
            int ii = 3;
            isPrime = true;
            double rootVal = Math.sqrt(primeVal);

            while (ii <= rootVal && isPrime) {
                if (primeVal % ii == 0) {
                    isPrime = false;
                } else {
                    ii += 2;
                }
            }
            if (!isPrime) {
                primeVal += 2; // If not prime, check the next odd number
            }
        }
        return primeVal;
    }

    // Display statistics
    public void displayStats() {
        System.out.println("\n=== Hash Table Statistics ===");
        System.out.println("Capacity: " + hashArray.length);
        System.out.println("Count: " + count);
        System.out.println("Load Factor: " + String.format("%.2f", getLoadFactor()));

        // Count collisions
        int used = 0;
        int formerlyUsed = 0;
        for (int i = 0; i < hashArray.length; i++) {
            if (hashArray[i].getState() == 1)
                used++;
            if (hashArray[i].getState() == -1)
                formerlyUsed++;
        }
        System.out.println("Used slots: " + used);
        System.out.println("Formerly used slots: " + formerlyUsed);
        System.out.println("Empty slots: " + (hashArray.length - used - formerlyUsed));
    }
}