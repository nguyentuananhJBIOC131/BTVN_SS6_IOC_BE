import java.util.Scanner;
public class Bai3_SS6_IOC_BE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] danhSachBienSo = new String[100];
        int soLuong = 0;
        int choice;

        do {
            System.out.println("\n**************** QUAN LY BIEN SO XE ****************");
            System.out.println("1. Them cac bien so xe");
            System.out.println("2. Hien thi danh sach bien so xe");
            System.out.println("3. Tim kiem bien so xe");
            System.out.println("4. Tim bien so xe theo ma tinh");
            System.out.println("5. Sap xep bien so xe tang dan");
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

            switch (choice) {
                case 1:
                    System.out.print("Nhap so luong bien so can them: ");
                    int n = scanner.nextInt();
                    scanner.nextLine();

                    for (int i = 0; i < n; i++) {
                        if (soLuong >= danhSachBienSo.length) {
                            System.out.println("-> Bo nho da day! Khong the them.");
                            break;
                        }

                        System.out.print("Nhap bien so thu " + (i + 1) + " (VD: 30F-123.45): ");
                        String bs = scanner.nextLine().trim().toUpperCase(); // Tu dong in hoa

                        String regex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

                        if (bs.matches(regex)) {
                            danhSachBienSo[soLuong] = bs;
                            soLuong++;
                            System.out.println("-> Them thanh cong!");
                        } else {
                            System.out.println("-> Sai dinh dang! Vui long nhap dung mau VD: 30F-123.45");
                        }
                    }
                    break;

                case 2:
                    if (soLuong == 0) {
                        System.out.println("-> Danh sach hien dang rong!");
                    } else {
                        System.out.println("--- DANH SACH BIEN SO ---");
                        for (int i = 0; i < soLuong; i++) {
                            System.out.println((i + 1) + ". " + danhSachBienSo[i]);
                        }
                    }
                    break;

                case 3:
                    if (soLuong == 0) {
                        System.out.println("-> Danh sach rong, khong co de tim!");
                        break;
                    }
                    System.out.print("Nhap bien so can tim kiem chinh xac: ");
                    String searchExact = scanner.nextLine().trim().toUpperCase();
                    boolean foundExact = false;

                    for (int i = 0; i < soLuong; i++) {
                        if (danhSachBienSo[i].equals(searchExact)) {
                            System.out.println("-> Da tim thay '" + danhSachBienSo[i] + "' tai vi tri so " + (i + 1));
                            foundExact = true;
                            break;
                        }
                    }
                    if (!foundExact) {
                        System.out.println("-> Khong tim thay bien so nay trong he thong.");
                    }
                    break;

                case 4:
                    if (soLuong == 0) {
                        System.out.println("-> Danh sach rong!");
                        break;
                    }
                    System.out.print("Nhap ma tinh can tim (VD: 29, 30, 51): ");
                    String maTinh = scanner.nextLine().trim();
                    boolean foundProvince = false;

                    System.out.println("--- KET QUA TIM KIEM MA TINH " + maTinh + " ---");
                    for (int i = 0; i < soLuong; i++) {
                        if (danhSachBienSo[i].startsWith(maTinh)) {
                            System.out.println(danhSachBienSo[i]);
                            foundProvince = true;
                        }
                    }
                    if (!foundProvince) {
                        System.out.println("-> Khong co bien so nao thuoc ma tinh nay.");
                    }
                    break;

                case 5:
                    if (soLuong == 0) {
                        System.out.println("-> Danh sach rong, khong co gi de sap xep!");
                        break;
                    }

                    for (int i = 0; i < soLuong - 1; i++) {
                        for (int j = 0; j < soLuong - 1 - i; j++) {
                            if (danhSachBienSo[j].compareTo(danhSachBienSo[j + 1]) > 0) {
                                String temp = danhSachBienSo[j];
                                danhSachBienSo[j] = danhSachBienSo[j + 1];
                                danhSachBienSo[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("-> Da sap xep xong tang dan! (Chon Menu 2 de xem ket qua)");
                    break;

                case 6:
                    System.out.println("-> Chuong trinh ket thuc. Tam biet!");
                    break;

                default:
                    System.out.println("-> Lua chon khong hop le. Vui long chon tu 1 den 6.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
