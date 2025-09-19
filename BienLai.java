import java.util.Scanner;

public class BienLai {
    private KhachHang khachHang;
    private int chiSoCu;
    private int chiSoMoi;
    private double soTienPhaiTra;

    // Ham tinh tien dien theo cong thuc: (chi so moi - chi so cu) * 750
    private static final double GIA_TIEN_DIEN = 750.0;

    // Constructor mac dinh
    public BienLai() {
        this.khachHang = new KhachHang();
    }

    // Constructor co tham so
    public BienLai(KhachHang khachHang, int chiSoCu, int chiSoMoi) {
        this.khachHang = khachHang;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
        this.soTienPhaiTra = tinhTienDien();
    }

    // Cac getter methods
    public KhachHang getKhachHang() {
        return khachHang;
    }

    public int getChiSoCu() {
        return chiSoCu;
    }

    public int getChiSoMoi() {
        return chiSoMoi;
    }

    public double getSoTienPhaiTra() {
        return soTienPhaiTra;
    }

    // Cac setter methods
    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public void setChiSoCu(int chiSoCu) {
        this.chiSoCu = chiSoCu;
        this.soTienPhaiTra = tinhTienDien(); // Tinh lai tien khi thay doi chi so
    }

    public void setChiSoMoi(int chiSoMoi) {
        this.chiSoMoi = chiSoMoi;
        this.soTienPhaiTra = tinhTienDien(); // Tinh lai tien khi thay doi chi so
    }

    // Phuong thuc tinh tien dien
    public double tinhTienDien() {
        if (chiSoMoi >= chiSoCu) {
            return (chiSoMoi - chiSoCu) * GIA_TIEN_DIEN;
        } else {
            System.out.println("Loi: Chi so moi khong the nho hon chi so cu!");
            return 0;
        }
    }

    // Phuong thuc nhap thong tin bien lai
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== NHAP THONG TIN BIEN LAI ===");

        // Nhap thong tin khach hang
        System.out.println("Nhap thong tin khach hang:");
        khachHang.nhapThongTin();

        // Nhap chi so cu
        System.out.print("Nhap chi so cu: ");
        this.chiSoCu = scanner.nextInt();

        // Nhap chi so moi
        do {
            System.out.print("Nhap chi so moi: ");
            this.chiSoMoi = scanner.nextInt();

            if (this.chiSoMoi < this.chiSoCu) {
                System.out.println("Chi so moi phai lon hon hoac bang chi so cu. Vui long nhap lai!");
            }
        } while (this.chiSoMoi < this.chiSoCu);

        // Tinh tien dien
        this.soTienPhaiTra = tinhTienDien();
    }

    // Phuong thuc hien thi thong tin bien lai
    public void hienThiThongTin() {
        System.out.println("\n=== THONG TIN BIEN LAI TIEN DIEN ===");

        // Hien thi thong tin khach hang
        khachHang.hienThiThongTin();

        // Hien thi thong tin su dung dien
        System.out.println("Chi so cu: " + chiSoCu);
        System.out.println("Chi so moi: " + chiSoMoi);
        System.out.println("So dien su dung: " + (chiSoMoi - chiSoCu) + " kWh");
        System.out.printf("So tien phai tra: %.0f VND%n", soTienPhaiTra);
        System.out.println("=====================================");
    }

    @Override
    public String toString() {
        return "BienLai{" +
                "khachHang=" + khachHang +
                ", chiSoCu=" + chiSoCu +
                ", chiSoMoi=" + chiSoMoi +
                ", soTienPhaiTra=" + soTienPhaiTra +
                '}';
    }
}