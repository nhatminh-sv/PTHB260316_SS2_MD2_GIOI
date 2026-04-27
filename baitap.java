package decision_marking;
import java.util.Scanner;
public class baitap {
    public static boolean isArmstrong(int n) {
            int temp = n, sum = 0;
            int k = String.valueOf(n).length();

            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, k);
                temp /= 10;
            }
            return sum == n;
        }

        // ===== ĐỌC SỐ =====
        public static void readNumber(int n) {
            int hundreds = n / 100;
            int tens = (n / 10) % 10;
            int units = n % 10;

            String[] so = {"không","một","hai","ba","bốn",
                    "năm","sáu","bảy","tám","chín"};

            System.out.print(so[hundreds] + " trăm ");

            if (tens == 0) {
                if (units != 0) System.out.print("lẻ ");
            } else if (tens == 1) {
                System.out.print("mười ");
            } else {
                System.out.print(so[tens] + " mươi ");
            }

            if (units == 1 && tens > 1) System.out.print("mốt");
            else if (units == 5 && tens > 0) System.out.print("lăm");
            else if (units != 0) System.out.print(so[units]);
        }

        // ===== TAM GIÁC =====
        public static void triangle(int a, int b, int c) {
            if (a + b <= c || a + c <= b || b + c <= a) {
                System.out.println("Ba cạnh không tạo thành tam giác");
                return;
            }

            if (a == b && b == c) {
                System.out.println("Tam giác đều");
            } else if (a == b || a == c || b == c) {
                System.out.println("Tam giác cân");
            } else if (a*a + b*b == c*c ||
                    a*a + c*c == b*b ||
                    b*b + c*c == a*a) {
                System.out.println("Tam giác vuông");
            } else {
                System.out.println("Tam giác thường");
            }
        }


        public static int sumDigits(int n) {
            n = Math.abs(n);
            int sum = 0;

            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            return sum;
        }


        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Armstrong");
                System.out.println("2. Đọc số 100-999");
                System.out.println("3. Kiểm tra tam giác");
                System.out.println("4. Tổng chữ số");
                System.out.println("5. Thoát");
                System.out.print("Chọn: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Nhập N: ");
                        int N = sc.nextInt();
                        System.out.print("Armstrong: ");
                        for (int i = 0; i <= N; i++) {
                            if (isArmstrong(i)) System.out.print(i + " ");
                        }
                        break;

                    case 2:
                        System.out.print("Nhập số (100-999): ");
                        int num = sc.nextInt();
                        if (num < 100 || num > 999) {
                            System.out.println("Số không hợp lệ");
                        } else {
                            readNumber(num);
                        }
                        break;

                    case 3:
                        System.out.print("Nhập 3 cạnh: ");
                        int a = sc.nextInt();
                        int b = sc.nextInt();
                        int c = sc.nextInt();
                        triangle(a, b, c);
                        break;

                    case 4:
                        System.out.print("Nhập số: ");
                        int x = sc.nextInt();
                        System.out.println("Tổng chữ số = " + sumDigits(x));
                        break;

                    case 5:
                        System.out.println("Thoát");
                        break;

                    default:
                        System.out.println("Chọn sai!");
                }

            } while (choice != 5);

            sc.close();
        }
    }

