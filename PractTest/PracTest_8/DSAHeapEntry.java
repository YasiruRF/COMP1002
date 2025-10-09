/**
 * DSAHeapEntry - Represents an entry in the heap with priority and value
 */
public class DSAHeapEntry {
    private int priority;
    private Object value;

    /**
     * Constructor
     * 
     * @param priority The priority of this entry
     * @param value    The value/data stored in this entry
     */
    public DSAHeapEntry(int priority, Object value) {
        this.priority = priority;
        this.value = value;
    }

    /**
     * Get the priority of this entry
     * 
     * @return The priority value
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Set the priority of this entry
     * 
     * @param priority The new priority value
     */
    public void setPriority(int priority) {
        this.priority = priority;
    }

    /**
     * Get the value stored in this entry
     * 
     * @return The value object
     */
    public Object getValue() {
        return value;
    }

    /**
     * Set the value of this entry
     * 
     * @param value The new value object
     */
    public void setValue(Object value) {
        this.value = value;
    }

    /**
     * String representation of the entry
     * 
     * @return String showing priority and value
     */
    @Override
    public String toString() {
        return "Priority: " + priority + ", Value: " + value;
    }
}