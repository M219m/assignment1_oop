public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the number of lockers must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public Locker addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("the locker room is full");
        }
        Locker locker = new Locker(count + 1, size);
        lockers[count] = locker;
        count++;
        return locker;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("no student");
        }
        if (find(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.fits(student) && (best == null || locker.getSize() < best.getSize())) {
                best = locker;
            }
        }
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

    public Locker find(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker where(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    public int getOccupiedCount() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }

    public int getFreeVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    public int getOccupiedVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    public int getBagsVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getOwner().getBagSize();
            }
        }
        return result;
    }

    public int getEmptyVolume() {
        return getOccupiedVolume() - getBagsVolume();
    }

    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append(lockers[i].toString());
        }
        return sb.toString();
    }

    public String getReport() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(lockers[i].toReportString()).append("\n");
        }
        sb.append("Occupied lockers: ").append(getOccupiedCount()).append(" of ").append(count).append("\n");
        sb.append("Free volume: ").append(getFreeVolume()).append(" l\n");
        sb.append("Occupied volume: ").append(getOccupiedVolume()).append(" l (bags ")
                .append(getBagsVolume()).append(" l, empty ").append(getEmptyVolume()).append(" l)");
        return sb.toString();
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return lockers.length;
    }

    public Locker getLocker(int number) {
        if (number < 1 || number > count) {
            throw new IllegalArgumentException("there is no locker " + number);
        }
        return lockers[number - 1];
    }
}

