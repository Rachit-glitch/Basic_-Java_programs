//  Rachit Sanjel


import java.util.Scanner; // Scanner is fine; we just avoid built-in sorters.

public class RectangleSorter {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // We'll keep just the areas (length * width) in an array.
        double[] areas = askForAreas(in);   //  initial dataset

        // Main menu loop
        while (true) {
            printMenu();
            int choice = readInt(in);       //  read a menu choice (or show error)

            if (choice == 0) {              // quit option
                System.out.println("Goodbye");
                break;
            } else if (choice == 9) {       
                areas = askForAreas(in);
            } else if (choice == 1) {       // sort ASC
                if (!exists(areas)) {
                    System.out.println("Cannot sort an empty collection.");
                } else {
                    sortAsc(areas);       
                    System.out.println("Areas Smallest to Largest");
                    printArray(areas);
                }
            } else if (choice == 2) {      
                if (!exists(areas)) {
                    System.out.println("Cannot sort an empty collection.");
                } else {
                    sortDesc(areas);        
                    System.out.println("Areas Largest to Smallest");
                    printArray(areas);
                }
            } else if (choice == 3) {       // max
                if (!exists(areas)) {
                    System.out.println("Cannot find the maximum in an empty collection.");
                } else {
                    System.out.println("The Maximum Area is " + max(areas));
                }
            } else if (choice == 4) {       // min
                if (!exists(areas)) {
                    System.out.println("Cannot find the minimum in an empty collection.");
                } else {
                    System.out.println("The Minimum Area is " + min(areas));
                }
            } else if (choice == 5) {       // average
                if (!exists(areas)) {
                    System.out.println("Cannot get the average of an empty collection.");
                } else {
                    System.out.println("The Average Area is " + average(areas));
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }

        in.close();
    }

    // Ask for how many rectangles and then each length/width.
    private static double[] askForAreas(Scanner in) {
        System.out.println("Welcome to the Rectangle Sorter!");
        int n;

        // Keep asking until a positive size is given.
        while (true) {
            System.out.println("How many Rectangles are we creating?");
            if (in.hasNextInt()) {
                n = in.nextInt();
                in.nextLine(); 
                if (n > 0) break;
            } else {
                in.nextLine(); 
            }
            System.out.println("Please enter a positive integer for the size.");
        }

        double[] a = new double[n];

        // Length/width can be any decimal (positive, negative, or zero).
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the length for Rectangle " + i);
            double L = readDouble(in);

            System.out.println("Enter the width for Rectangle " + i);
            double W = readDouble(in);

            a[i] = L * W; // area definition
        }
        return a;
    }

    // Basic text menu (kept simple on purpose).
    private static void printMenu() {
        System.out.println("Choose from the following:");
        System.out.println("1. Sort Rectangles by Smallest to Largest");
        System.out.println("2. Sort Rectangles by Largest to Smallest");
        System.out.println("3. Get Maximum Area");
        System.out.println("4. Get Minimum Area");
        System.out.println("5. Get Average Area");
        System.out.println("9. Reenter Rectangle Data");
        System.out.println("0. To Quit");
    }

    // Selection sort (ascending). No built-in arrays/collections sorting.
    private static void sortAsc(double[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIdx]) minIdx = j;
            }
            // swap
            double t = a[i];
            a[i] = a[minIdx];
            a[minIdx] = t;
        }
    }

    // Selection sort (descending).
    private static void sortDesc(double[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] > a[maxIdx]) maxIdx = j;
            }
            double t = a[i];
            a[i] = a[maxIdx];
            a[maxIdx] = t;
        }
    }

    private static double min(double[] a) {
        double m = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < m) m = a[i];
        }
        return m;
    }

    private static double max(double[] a) {
        double m = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > m) m = a[i];
        }
        return m;
    }

    private static double average(double[] a) {
        double s = 0.0;
        for (double v : a) s += v;
        return s / a.length;
    }

    private static boolean exists(double[] a) {
        return a != null && a.length > 0;
    }

    private static void printArray(double[] a) {
        for (double v : a) {
            System.out.println(v);
        }
    }

    // Small input helpers: not fancy, just enough to re-prompt when needed.
    private static int readInt(Scanner in) {
        while (true) {
            if (in.hasNextInt()) {
                int x = in.nextInt();
                in.nextLine();
                return x;
            } else {
                in.nextLine();
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(Scanner in) {
        while (true) {
            if (in.hasNextDouble()) {
                double x = in.nextDouble();
                in.nextLine();
                return x;
            } else {
                in.nextLine();
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
