import java.util.Scanner;

public class Main {
    private static final int[] TASK1_SIZES = {10, 20, 20, 30, 50, 80};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = readLockers(scanner);
        if (room == null) {
            return;
        }
        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }
            try {
                runCommand(room, line);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static LockerRoom readLockers(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String countLine = scanner.nextLine().trim();
            if (countLine.isEmpty()) {
                continue;
            }
            if (!scanner.hasNextLine()) {
                System.out.println("Error: the sizes of the lockers are missing");
                return null;
            }
            String sizesLine = scanner.nextLine().trim();
            try {
                int n = parseNumber(countLine, "the number of lockers");
                String[] words = sizesLine.isEmpty() ? new String[0] : sizesLine.split("\\s+");
                if (words.length != n) {
                    throw new IllegalArgumentException("expected " + n + " sizes, got " + words.length);
                }
                LockerRoom room = new LockerRoom(n);
                for (String word : words) {
                    room.addLocker(parseNumber(word, "a locker size"));
                }
                return room;
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return null;
    }

    private static void runCommand(LockerRoom room, String line) {
        String[] words = line.split("\\s+");
        String command = words[0];

        if (command.equals("put")) {
            checkWords(words, 3, "put NAME SIZE");
            int size = parseNumber(words[2], "a bag size");
            Student student = new Student(words[1], size);
            Locker locker = room.put(student);
            System.out.println(student.getName() + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");
        } else if (command.equals("take")) {
            checkWords(words, 2, "take NAME");
            Locker locker = room.take(words[1]);
            System.out.println(words[1] + " took the bag from locker " + locker.getNumber());
        } else if (command.equals("where")) {
            checkWords(words, 2, "where NAME");
            Locker locker = room.where(words[1]);
            System.out.println(words[1] + ": locker " + locker.getNumber());
        } else if (command.equals("status")) {
            System.out.println(room.getStatus());
        } else if (command.equals("report")) {
            System.out.println(room.getReport());
        } else if (command.equals("day")) {
            checkWords(words, 2, "day BARCODE");
            runDay(words[1]);
        } else {
            throw new IllegalArgumentException("unknown command \"" + command + "\"");
        }
    }

    private static void runDay(String barcode) {
        if (!barcode.matches("\\d{6}")) {
            throw new IllegalArgumentException("a barcode must have 6 digits");
        }
        LockerRoom day = new LockerRoom(TASK1_SIZES.length);
        for (int size : TASK1_SIZES) {
            day.addLocker(size);
        }

        System.out.println("--- Day for barcode " + barcode + " ---");

        for (int i = 0; i < 6; i++) {
            int d = barcode.charAt(i) - '0';
            runCommandSafe(day, "put S" + (i + 1) + " " + (d + 1) * 5);
        }

        runCommandSafe(day, "take S2");
        runCommandSafe(day, "take S5");

        runCommandSafe(day, "put S7 40");
        runCommandSafe(day, "put S8 15");

        runCommandSafe(day, "report");
    }

    private static void runCommandSafe(LockerRoom room, String line) {
        System.out.println("> " + line);
        try {
            runCommand(room, line);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void checkWords(String[] words, int needed, String usage) {
        if (words.length != needed) {
            throw new IllegalArgumentException("usage: " + usage);
        }
    }

    private static int parseNumber(String text, String what) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(what + " must be a number, not \"" + text + "\"");
        }
    }
}
