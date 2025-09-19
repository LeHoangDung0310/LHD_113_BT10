import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyBienLaiTienDien {
    private static ArrayList<BienLai> danhSachBienLai = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int luaChon;

        do {
            hienThiMenu();
            System.out.print("Nhap lua chon cua ban: ");
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Doc bo ky tu xuong dong

            switch (luaChon) {
                case 1:
                    nhapDanhSachBienLai();
                    break;
                case 2:
                    hienThiDanhSachBienLai();
                    break;
                case 3:
                    thongKeTongTien();
                    break;
                case 4:
                    timKiemTheoMaCongTo();
                    break;
                case 0:
                    System.out.println("Cam on ban da su dung chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }
        } while (luaChon != 0);

        scanner.close();
    }

    public static void hienThiMenu() {
        System.out.println("\n=== CHUONG TRINH QUAN LY BIEN LAI TIEN DIEN ===");
        System.out.println("1. Nhap danh sach bien lai");
        System.out.println("2. Hien thi tat ca bien lai");
        System.out.println("3. Thong ke tong tien");
        System.out.println("4. Tim kiem theo ma cong to");
        System.out.println("0. Thoat chuong trinh");
        System.out.println("===============================================");
    }

    public static void nhapDanhSachBienLai() {
        System.out.print("Nhap so luong ho su dung dien: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Doc bo ky tu xuong dong

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin cho ho thu " + (i + 1) + " ---");
            BienLai bienLai = new BienLai();
            bienLai.nhapThongTin();
            danhSachBienLai.add(bienLai);
            System.out.println("Da nhap thanh cong bien lai cho ho thu " + (i + 1));
        }

        System.out.println("\nDa nhap thanh cong " + n + " bien lai!");
    }

    public static void hienThiDanhSachBienLai() {
        if (danhSachBienLai.isEmpty()) {
            System.out.println("Chua co bien lai nao trong he thong!");
            return;
        }

        System.out.println("\n=== DANH SACH TAT CA BIEN LAI ===");
        for (int i = 0; i < danhSachBienLai.size(); i++) {
            System.out.println("\n--- Bien lai thu " + (i + 1) + " ---");
            danhSachBienLai.get(i).hienThiThongTin();
        }
    }

    public static void thongKeTongTien() {
        if (danhSachBienLai.isEmpty()) {
            System.out.println("Chua co bien lai nao trong he thong!");
            return;
        }

        double tongTien = 0;
        int tongSoDien = 0;

        for (BienLai bienLai : danhSachBienLai) {
            tongTien += bienLai.getSoTienPhaiTra();
            tongSoDien += (bienLai.getChiSoMoi() - bienLai.getChiSoCu());
        }

        System.out.println("\n=== THONG KE TONG KET ===");
        System.out.println("Tong so bien lai: " + danhSachBienLai.size());
        System.out.println("Tong so dien su dung: " + tongSoDien + " kWh");
        System.out.printf("Tong so tien: %.0f VND%n", tongTien);
        System.out.printf("So tien trung binh moi ho: %.0f VND%n", tongTien / danhSachBienLai.size());
    }

    public static void timKiemTheoMaCongTo() {
        if (danhSachBienLai.isEmpty()) {
            System.out.println("Chua co bien lai nao trong he thong!");
            return;
        }

        System.out.print("Nhap ma so cong to can tim: ");
        String maCongTo = scanner.nextLine();

        boolean timThay = false;
        for (BienLai bienLai : danhSachBienLai) {
            if (bienLai.getKhachHang().getMaSoCongTo().equalsIgnoreCase(maCongTo)) {
                System.out.println("\n=== KET QUA TIM KIEM ===");
                bienLai.hienThiThongTin();
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay bien lai nao co ma cong to: " + maCongTo);
        }
    }
}