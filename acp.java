public class acp {
    public static void main(String[] args) {
        int num = 1234;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;          // Extract the last digit
            reversed = reversed * 10 + digit; // Append digit to reversed number
            num /= 10;                     // Remove the last digit from num
        }

        System.out.println("Reversed Number: " + reversed); // Output: 4321
    }
}

