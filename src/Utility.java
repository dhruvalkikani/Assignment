class Utility {
    // Print prime numbers from 1 to 50
    public static void printPrimeEmployeeCodes() {
        System.out.println("--- Prime Employee Codes ---");
        for (int i = 2; i <= 50; i++) {
            if (isPrime(i)) System.out.print(i + " ");
        }
        System.out.println("\n");
    }
    private static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
    // Print badge pattern of n levels
    public static void printBadgePattern(int levels) {
        System.out.println("--- Badge Pattern ---");
        for (int i = 1; i <= levels; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }
}