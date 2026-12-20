public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Error: Invalid capacity");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("Error: Locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }
    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() &&
                    lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: Invalid student");
        }

        if (findLocker(student.getName()) != null) {
            throw new IllegalStateException("Error: Student already has a locker");
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }

        if (best == null) {
            throw new IllegalStateException("Error: No suitable locker");
        }

        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = findLocker(name);

        if (locker == null) {
            throw new IllegalStateException("Error: Student has no locker");
        }

        locker.take();
        return locker;
    }
    public String status() {
        String result = "";

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            result += "Locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l): ";

            if (locker.isFree()) {
                result += "free\n";
            } else {
                result += locker.getOwner().getName() + "\n";
            }
        }
        return result;
    }

    public String report() {
        String result = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            result += "Locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l): ";

            if (locker.isFree()) {
                result += "free\n";
                freeVolume += locker.getSize();
            } else {
                Student owner = locker.getOwner();

                result += owner.getName()
                        + ", bag " + owner.getBagSize()
                        + " l, empty " + locker.getEmptySpace()
                        + " l\n";

                occupied++;
                occupiedVolume += locker.getSize();
                bagVolume += owner.getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }

        result += "Occupied lockers: " + occupied + " of " + count + "\n";
        result += "Free volume: " + freeVolume + " l\n";
        result += "Occupied volume: " + occupiedVolume
                + " l (bags " + bagVolume
                + " l, empty " + emptyVolume + " l)";

        return result;
    }
}