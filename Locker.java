public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: Invalid locker number");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: Invalid locker size");
        }
        this.number = number;
        this.size = size;
    }
    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }
    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: Invalid student");
        }
        if (!isFree()) {
            throw new IllegalStateException("Error: Locker is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("Error: Bag is too large");
        }
        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalStateException("Error: Locker is empty");
        }
        owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
}
