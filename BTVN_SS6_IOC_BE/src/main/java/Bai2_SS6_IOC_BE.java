import java.util.Scanner;
import java.util.regex.Pattern;
public class Bai2_SS6_IOC_BE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        String hoTen = "";
        String email = "";
        String soDienThoai = "";
        String matKhau = "";
        boolean daNhapThongTin = false;

        do {
            System.out.println(" QUAN LY NGUOI DUNG ");
            System.out.println("1. Nhap thong tin nguoi dung");
            System.out.println("2. Chuan hoa ho ten");
            System.out.println("3. Kiem tra email hop le");
            System.out.println("4. Kiem tra so dien thoai hop le");
            System.out.println("5. Kiem tra mat khau hop le");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");

            if (!scanner.hasNextInt()) {
                System.out.println("-> Vui long nhap so!");
                scanner.next();
                choice = 0;
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice >= 2 && choice <= 5 && !daNhapThongTin) {
                System.out.println("-> Vui long Nhap thong tin nguoi dung (Chon 1) truoc!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhap ho ten: ");
                    hoTen = scanner.nextLine();
                    System.out.print("Nhap email: ");
                    email = scanner.nextLine();
                    System.out.print("Nhap so dien thoai: ");
                    soDienThoai = scanner.nextLine();
                    System.out.print("Nhap mat khau: ");
                    matKhau = scanner.nextLine();
                    daNhapThongTin = true;
                    System.out.println("-> Da luu thong tin!");
                    break;

                case 2:
                    String[] words = hoTen.trim().split("\\s+");
                    StringBuilder hoTenChuan = new StringBuilder();
                    for (String w : words) {
                        if (!w.isEmpty()) {
                            hoTenChuan.append(Character.toUpperCase(w.charAt(0)));
                            hoTenChuan.append(w.substring(1).toLowerCase());
                            hoTenChuan.append(" ");
                        }
                    }
                    hoTen = hoTenChuan.toString().trim();
                    System.out.println("-> Ho ten sau khi chuan hoa: " + hoTen);
                    break;

                case 3:
                    String emailRegex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
                    if (email.matches(emailRegex)) {
                        System.out.println("-> Email hop le!");
                    } else {
                        System.out.println("-> Email KHONG hop le!");
                    }
                    break;

                case 4:
                    String phoneRegex = "^0[35789]\\d{8}$";
                    if (soDienThoai.matches(phoneRegex)) {
                        System.out.println("-> So dien thoai hop le!");
                    } else {
                        System.out.println("-> So dien thoai KHONG hop le!");
                    }
                    break;

                case 5:
                    String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$";
                    if (matKhau.matches(passwordRegex)) {
                        System.out.println("-> Mat khau hop le!");
                    } else {
                        System.out.println("-> Mat khau KHONG hop le!");
                    }
                    break;

                case 6:
                    System.out.println("-> Tam biet!");
                    break;

                default:
                    System.out.println("-> Lua chon khong ton tai!");
            }

        } while (choice != 6);

        scanner.close();
    }
}
