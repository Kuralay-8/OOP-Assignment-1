public class Student {
    private String name;
    private int bagSize;
    public Student(String name, int bagSize) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Error: Invalid name");
        }
        this.name = name;
        setBagSize(bagSize);
    }
    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }
    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: Invalid bag size");
        }
        this.bagSize = size;
    }
}