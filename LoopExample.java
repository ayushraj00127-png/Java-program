class LoopExample {
    public static void main(String[] args) {
        // 1. FOR LOOP
        System.out.println("For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        // 2. WHILE LOOP
        System.out.println("\nWhile Loop:");
        int j = 1;
        while (j <= 5) {
            System.out.println("j = " + j);
            j++;
        }

        // 3. DO-WHILE LOOP
        System.out.println("\nDo-While Loop:");
        int k = 1;
        do {
            System.out.println("k = " + k);
            k++;
        } while (k <= 5);

        // 4. FOR-EACH LOOP
        System.out.println("\nFor-Each Loop:");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            System.out.println("Number = " + num);
        }

        // 5. CONTINUE STATEMENT
        System.out.println("\nContinue Example:");
        for (int y = 1; y <= 5; y++) {
            if (y == 3) {
                continue; 
            }
            System.out.println("y = " + y);
        }
    }
}