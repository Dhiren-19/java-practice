class Patterns {
    public static void Pattern1(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern2(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern3(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern4(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(j + 1);
            }
            System.out.println();
        }
    }
    public static void pattern5(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print((i + 1) + " ");
            }
            System.out.println();
        }
    }
    public static void pattern6(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print((j + 1) + " ");
            }
            System.out.println();
        }
    }
    public static void pattern7(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("* ");
            }
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print("  ");
            }
            System.out.println();
        }
    }
    public static void pattern8(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < 2 * (n - i) - 1; j++) {
                System.out.print("* ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            System.out.println();
        }
    }
    public static void pattern9(int n) {
        for (int i = 1; i < 2 * n; i++) {
            int stars = i;
            if (i > n) {
                stars = 2 * n - i;
            }
            for (int j = 0; j < stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void pattern10(int n) {
        int start = 1;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                start = 0;
            } else {
                start = 1;
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(start + " ");
                start = 1 - start;
            }
            System.out.println();
        }
    }
    public static void pattern11(int n) {
        for (int i = 0; i < n; i++) {
            // Numbers going up
            for (int j = 0; j <= i; j++) {
                System.out.print((j + 1) + " ");
            }
            // Space
            for (int j = 0; j < 4 * (n - i - 1); j++) {
                System.out.print(" ");
            }
            // Numbers going down
            for (int j = i; j >= 0; j--) {
                System.out.print((j + 1) + " ");
            }
            System.out.println();
        }
    }
    public static void pattern12(int n) {
        int count = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(count + " ");
                count++;
            }
            System.out.println();
        }
    }
    public static void pattern13(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                char ch = (char) ('A' + j);
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public static void pattern14(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                char ch = (char) ('A' + j);
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public static void pattern15(int n) {
        for (int i = 0; i < n; i++) {
            char ch = (char) ('A' + i);
            for (int j = 0; j <= i; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public static void pattern16(int n) {
        for (int i = 0; i < n; i++) {
            // Space
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print("  ");
            }
            // Characters
            char ch = 'A';
            int breakpoint = (2 * i + 1) / 2;
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print(ch + " ");
                if (j < breakpoint) {
                    ch++;
                } else {
                    ch--;
                }
            }
            System.out.println();
        }
    }
    public static void pattern17(int n) {
        for (int i = 0; i < n; i++) {
            char ch = (char) ('A' + n - i - 1);
            for (int j = 0; j <= i; j++) {
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }
    }
    public static void pattern18(int n) {
        // First half
        int space = 0;
        for (int i = 0; i < n; i++) {
            // Stars
            for (int j = 1; j <= n - i; j++) {
                System.out.print("*");
            }
            // Space
            for (int j = 0; j < space; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= n - i; j++) {
                System.out.print("*");
            }
            space += 2;
            System.out.println();
        }

        // Second half
        for (int i = 0; i < n; i++) {
            // Stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            // Space
            int gap = 2 * (n - i) - 2;
            for (int j = 0; j < gap; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern19(int n) {
        for (int i = 1; i < 2 * n; i++) {
            int stars = i;
            if (i > n) {
                stars = 2 * n - i;
            }
            // Stars
            for (int j = 0; j < stars; j++) {
                System.out.print("*");
            }
            int space = 2 * (n - stars);
            // Space
            for (int j = 0; j < space; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 0; j < stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern20(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0 || i == n - 1 || j == n - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern21(int n) {
        for (int i = 0; i < 2 * n - 1; i++) {
            for (int j = 0; j < 2 * n - 1; j++) {
                int top = i;
                int left = j;
                int right = (2 * n - 2) - j;
                int down = (2 * n - 2) - i;
                System.out.print(n - Math.min(Math.min(top, down), Math.min(left, right)));
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n = 5;

        System.out.println("\nPattern 1");
        Pattern1(n);

        System.out.println("\nPattern 2");
        pattern2(n);

        System.out.println("\nPattern 3");
        pattern3(n);

        System.out.println("\nPattern 4");
        pattern4(n);

        System.out.println("\nPattern 5");
        pattern5(n);

        System.out.println("\nPattern 6");
        pattern6(n);

        System.out.println("\nPattern 7");
        pattern7(n);

        System.out.println("\nPattern 8");
        pattern8(n);

        System.out.println("\nPattern 9");
        pattern9(n);

        System.out.println("\nPattern 10");
        pattern10(n);

        System.out.println("\nPattern 11");
        pattern11(n);

        System.out.println("\nPattern 12");
        pattern12(n);

        System.out.println("\nPattern 13");
        pattern13(n);

        System.out.println("\nPattern 14");
        pattern14(n);

        System.out.println("\nPattern 15");
        pattern15(n);

        System.out.println("\nPattern 16");
        pattern16(n);

        System.out.println("\nPattern 17");
        pattern17(n);

        System.out.println("\nPattern 18");
        pattern18(n);

        System.out.println("\nPattern 19");
        pattern19(n);

        System.out.println("\nPattern 20");
        pattern20(n);

        System.out.println("\nPattern 21");
        pattern21(n);
    }
}