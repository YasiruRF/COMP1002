public class DSAHashEntry {
    private String key;
    private Object value;
    private int state; // 0 = never used, 1 = occupied, -1 = deleted

    public DSAHashEntry() {
        key = "";
        value = null;
        state = 0;
    }

    public DSAHashEntry(String inKey, Object inValue) {
        key = inKey;
        value = inValue;
        state = 1;
    }

    // Getters
    public String getKey() {
        return key;
    }

    public Object getValue() {
        return value;
    }

    public int getState() {
        return state;
    }

    // Setters
    public void setKey(String inKey) {
        key = inKey;
    }

    public void setValue(Object inValue) {
        value = inValue;
    }

    public void setState(int inState) {
        state = inState;
    }
}