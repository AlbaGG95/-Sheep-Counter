public class SheepCounter {
    public static void main(String[] args) {
        boolean[] list1 = {
            true, true, true, false, true, true, true, true, true, false,
            true, false, true, false, false, true, true, true, true, true,
            false, false, true, true
        };

        boolean[] list2 = { false, false, false };

        printSheepCount(list1);
        printSheepCount(list2);
    }

    private static void printSheepCount(boolean[] list) {
        int count = 0;

        for (int i = 0; i < list.length; i++) {
            if (list[i]) {
                count++;
            }
        }

        if (count > 0) {
            System.out.println("There are " + count + " sheep in total");
        }

        if (count == 0) {
            System.out.println("UPS!!! Wolfs eaten Sheeps");
        }
    }
}
