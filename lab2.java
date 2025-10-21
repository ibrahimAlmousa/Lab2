import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;


public class lab2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);


        //11111111111111111111111111111111111111111111111
//        String[] data = { "cat", "dog", "red", "is", "am" };
//        String largest = data[0];
//
//        for (int i = 1; i < data.length; i++) {
//            if (data[i].length() > largest.length()) {
//                largest = data[i];
//            }
//        }
//        System.out.println("The largest word is: " + largest);



        //222222222222222222222222222222222222222222222222
//        int[] data = {1, 1, 1, 3, 3, 5};
//        int[] elementsToCheck = {3, 1, 9};
//
//        for (int i = 0; i < elementsToCheck.length; i++) {
//            int count = 0;
//
//            for (int j = 0; j < data.length; j++) {
//                if (data[j] == elementsToCheck[i]) {
//                    count++;
//                }
//            }
//
//            System.out.println(elementsToCheck[i] + " occurs " + count + (count == 1 ? " time" : " times"));
//        }




        //333333333333333333333333333333333333333333333
//        int[] arr = {1, 4, 17, 7, 25, 3, 100};
//        System.out.println("Original Array: " + Arrays.toString(arr));
//
//        System.out.print("Enter value of k: ");
//        int k = input.nextInt();
//
//        Arrays.sort(arr);
//
//        System.out.println(k + " largest elements of the said array are:");
//        for (int i = arr.length - 1; i >= arr.length - k; i--) {
//            System.out.print(arr[i] + " ");
//        }



        //4444444444444444444444444444444444444444444444444444444444444

//        int[] arr = {5, 4, 3, 2, 1};
//        System.out.println("Original Array: " + Arrays.toString(arr));
//
//        reverseArray(arr);
//
//        System.out.println("Reversed Array:");
//        for (int num : arr) {
//            System.out.print(num + " ");
//        }
//    }
//
//    public static void reverseArray(int[] arr) {
//        int start = 0;
//        int end = arr.length - 1;
//        int temp;
//
//        while (start < end) {
//            temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//            start++;
//            end--;
//        }


        //5555555555555555555555555555555555
//        System.out.print("Enter the size of the array: ");
//        int size = input.nextInt();
//        int[] arr = new int[size];
//
//        int choice;
//        boolean exit = false;
//
//        while (!exit) {
//            System.out.println("\n--- MENU ---");
//            System.out.println("1. Accept elements of an array");
//            System.out.println("2. Display elements of an array");
//            System.out.println("3. Search element within array");
//            System.out.println("4. Sort the array");
//            System.out.println("5. Stop");
//            System.out.print("Enter your choice: ");
//            choice = input.nextInt();
//
//            switch (choice) {
//                case 1:
//                    System.out.println("Enter " + size + " elements:");
//                    for (int i = 0; i < size; i++) {
//                        arr[i] = input.nextInt();
//                    }
//                    break;
//
//                case 2:
//                    System.out.println("Array elements:");
//                    for (int num : arr) {
//                        System.out.print(num + " ");
//                    }
//                    System.out.println();
//                    break;
//
//                case 3:
//                    System.out.print("Enter element to search: ");
//                    int search = input.nextInt();
//                    boolean found = false;
//                    for (int i = 0; i < arr.length; i++) {
//                        if (arr[i] == search) {
//                            System.out.println("Element found at position " + (i + 1));
//                            found = true;
//                            break;
//                        }
//                    }
//                    if (!found) {
//                        System.out.println("Element not found");
//                    }
//                    break;
//
//                case 4:
//                    Arrays.sort(arr);
//                    System.out.println("Array sorted successfully");
//                    break;
//
//                case 5:
//                    exit = true;
//                    System.out.println("Program stopped");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice ");
//            }
//        }


        //666666666666666666666666666666666666666

//        Random rand = new Random();
//
//        System.out.print("Enter the minimum value of the range: ");
//        int min = input.nextInt();
//
//        System.out.print("Enter the maximum value of the range: ");
//        int max = input.nextInt();
//
//        System.out.print("Enter the number of random numbers to generate: ");
//        int count = input.nextInt();
//
//        System.out.println(count + " Random numbers within the specified range:");
//
//        for (int i = 0; i < count; i++) {
//            System.out.print(generateRandom(min, max, rand) + " ");
//        }
//    }
//
//    public static int generateRandom(int min, int max, Random rand) {
//        return rand.nextInt((max - min) + 1) + min;




        //7777777777777777777777777777777777777777777777777777
//        System.out.print("Enter a password: ");
//        String password = input.nextLine();
//
//        int totalScore = 0;
//        totalScore += checkLength(password);
//        totalScore += checkSpecialCharacters(password);
//        totalScore += checkUpperCaseLowerCase(password);
//
//        System.out.println("\nTotal Score: " + totalScore);
//
//        if (totalScore >= 8) {
//            System.out.println("Password is strong.");
//        } else if (totalScore >= 5) {
//            System.out.println("Password is moderately strong.");
//        } else {
//            System.out.println("Password is weak.");
//        }
//    }
//
//    // 1️⃣ فحص الطول
//    public static int checkLength(String password) {
//        int length = password.length();
//        if (length <= 5)
//            return 0;
//        else if (length <= 7)
//            return 2;
//        else
//            return 3;
//    }
//
//    // 2️⃣ فحص وجود رموز خاصة
//    public static int checkSpecialCharacters(String password) {
//        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*"))
//            return 2;
//        else
//            return 0;
//    }
//
//    // 3️⃣ فحص وجود حروف كبيرة وصغيرة
//    public static int checkUpperCaseLowerCase(String password) {
//        boolean hasUpper = password.matches(".*[A-Z].*");
//        boolean hasLower = password.matches(".*[a-z].*");
//
//        if (hasUpper && hasLower)
//            return 3;
//        else
//            return 0;



        //888888888888888888888888888888888888888

//        System.out.print("Enter the number of Fibonacci terms to generate: ");
//        int n = input.nextInt();
//
//        System.out.println("Fibonacci sequence with " + n + " terms:");
//        generateFibonacci(n);
//    }

//    public static void generateFibonacci(int n) {
//        int first = 0, second = 1;
//
//        for (int i = 0; i < n; i++) {
//            System.out.print(first + " ");
//            int next = first + second;
//            first = second;
//            second = next;
//        }
    }
}
