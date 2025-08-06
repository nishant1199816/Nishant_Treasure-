class Practice {
    static int count = 0;

    public static void towerOfHanoi(int n, String source, String helper, String destination) {
        if (n == 0) {
            return; // No disk to move
        }

        // Step 1: Move n-1 disks from source to helper
        towerOfHanoi(n - 1, source, destination, helper);

        // Step 2: Move 1 disk from source to destination
        count++;
        System.out.println("Step " + count + ": transfer disk " + n + " from " + source + " to " + destination);

        // Step 3: Move n-1 disks from helper to destination
        towerOfHanoi(n - 1, helper, source, destination);
    }

    public static void main(String[] args) {
        int n = 3;
        towerOfHanoi(n, "S", "H", "D");
        System.out.println("Total steps: " + count);
    }
}
