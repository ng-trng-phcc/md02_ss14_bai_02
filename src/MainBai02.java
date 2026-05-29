import java.util.ArrayList;
import java.util.Scanner;

public class MainBai02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào các chuỗi (cách nhau bởi space): ");
        String input = scanner.nextLine();

        /*
        * - Cho phép user nhập nhiều chuỗi cùng 1 lúc cách nhau bởi dấu space
        * - Bằng cách split theo dấu space từ input gốc
        */
        String[] parts = input.split(" ");

        ArrayList<String> list = new ArrayList<>();

        for (String part : parts) {
            list.add(part);
        }

        ArrayList<Integer> validNumbers = new ArrayList<>();
        int invalidCount = 0;

        for (int i = 0; i < list.size(); i++) {
            try {
                int num = Integer.parseInt(list.get(i));
                validNumbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi tại index " + i + ": \"" + list.get(i) + "\" không phải số nguyên");
                invalidCount++;
            }
        }

        System.out.println("Số chuỗi hợp lệ: " + validNumbers.size());
        System.out.println("Số chuỗi không hợp lệ: " + invalidCount);
        System.out.println("Danh sách số nguyên hợp lệ: " + validNumbers);
    }
}
