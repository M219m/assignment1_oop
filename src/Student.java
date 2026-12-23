public class Student {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("a student must have a name");
        }
        this.name = name.trim();
        setBagSize(bagSize);
    }

    public void setBagSize(int size) {
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("a bag must have " + MIN_SIZE + "-" + MAX_SIZE + " l");
        }
        this.bagSize = size;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }
}
