import java.util.Scanner;

public class Main {

    public int[] nthTerm(int[] arr, int target) {
        for (int j = 1; j < arr.length; j++) {
            if (j == target) {
                return new int[]{arr[j - 1]};
            }
        }
        return new int[]{-1};
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter size of the series");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the value : ");
            arr[i] = scanner.nextInt();
        }

        System.out.println("Enter the target number");
        int target = scanner.nextInt();

        Main main = new Main();

        int[] result = main.nthTerm(arr, target);
        System.out.println(result[0]);
    }
}
