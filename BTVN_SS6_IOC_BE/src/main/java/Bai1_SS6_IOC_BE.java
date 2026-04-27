import java.util.Scanner;
public class Bai1_SS6_IOC_BE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] diem = null;
        int choice;

        do {
            System.out.println("\n*****************QUAN LY DIEM SV*****************");
            System.out.println("1. Nhap danh sach diem sinh vien");
            System.out.println("2. In danh sach diem");
            System.out.println("3. Tinh diem trung binh cua cac sinh vien");
            System.out.println("4. Tim diem cao nhat va thap nhat");
            System.out.println("5. Dem so luong sinh vien dat va truot");
            System.out.println("6. Sap xep diem tang dan");
            System.out.println("7. Thong ke so luong sinh vien gioi va xuat sac");
            System.out.println("8. Thoat");
            System.out.print("Lua chon cua ban: ");
            choice = scanner.nextInt();

            if (choice >= 2 && choice <= 7 && diem == null) {
                System.out.println("-> Vui long nhap danh sach diem (Chon 1) truoc khi thuc hien chuc nang nay!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhap so luong sinh vien: ");
                    int n = scanner.nextInt();
                    if (n <= 0) {
                        System.out.println("-> So luong phai lon hon 0.");
                        break;
                    }
                    diem = new double[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap diem cua sinh vien thu " + (i + 1) + ": ");
                        diem[i] = scanner.nextDouble();
                    }
                    System.out.println("-> Da nhap thanh cong danh sach diem!");
                    break;

                case 2:
                    System.out.print("Danh sach diem: ");
                    for (int i = 0; i < diem.length; i++) {
                        System.out.print(diem[i] + "  ");
                    }
                    System.out.println();
                    break;

                case 3:
                    double sum = 0;
                    for (int i = 0; i < diem.length; i++) {
                        sum += diem[i];
                    }
                    double avg = sum / diem.length;
                    System.out.printf("Diem trung binh cua lop: %.2f\n", avg);
                    break;

                case 4:
                    double max = diem[0];
                    double min = diem[0];
                    for (int i = 1; i < diem.length; i++) {
                        if (diem[i] > max) max = diem[i];
                        if (diem[i] < min) min = diem[i];
                    }
                    System.out.println("Diem cao nhat: " + max);
                    System.out.println("Diem thap nhat: " + min);
                    break;

                case 5:
                    int dat = 0, truot = 0;
                    for (int i = 0; i < diem.length; i++) {
                        if (diem[i] >= 5.0) dat++;
                        else truot++;
                    }
                    System.out.println("So sinh vien dat (>=5): " + dat);
                    System.out.println("So sinh vien truot (<5): " + truot);
                    break;

                case 6:
                    for (int i = 0; i < diem.length - 1; i++) {
                        for (int j = 0; j < diem.length - 1 - i; j++) {
                            if (diem[j] > diem[j + 1]) {
                                double temp = diem[j];
                                diem[j] = diem[j + 1];
                                diem[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("-> Da sap xep diem theo thu tu tang dan. Hay chon (2) de xem ket qua.");
                    break;

                case 7:
                    int gioi = 0;
                    for (int i = 0; i < diem.length; i++) {
                        if (diem[i] >= 8.0) gioi++;
                    }
                    System.out.println("So luong sinh vien gioi va xuat sac (>=8): " + gioi);
                    break;

                case 8:
                    System.out.println("-> Cam on ban da su dung phan mem. Tam biet!");
                    break;

                default:
                    System.out.println("-> Lua chon khong hop le. Vui long chon tu 1 den 8.");
            }

        } while (choice != 8);

        scanner.close();
    }
}
