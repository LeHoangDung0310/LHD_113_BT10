import java.util.Scanner;

public class KhachHang {
    private String hoTenChuHo;
    private String soNha;
    private String maSoCongTo;

    // Constructor mac dinh
    public KhachHang() {
    }

    // Constructor co tham so
    public KhachHang(String hoTenChuHo, String soNha, String maSoCongTo) {
        this.hoTenChuHo = hoTenChuHo;
        this.soNha = soNha;
        this.maSoCongTo = maSoCongTo;
    }

    // Cac getter methods
    public String getHoTenChuHo() {
        return hoTenChuHo;
    }

    public String getSoNha() {
        return soNha;
    }

    public String getMaSoCongTo() {
        return maSoCongTo;
    }

    // Cac setter methods
    public void setHoTenChuHo(String hoTenChuHo) {
        this.hoTenChuHo = hoTenChuHo;
    }

    public void setSoNha(String soNha) {
        this.soNha = soNha;
    }

    public void setMaSoCongTo(String maSoCongTo) {
        this.maSoCongTo = maSoCongTo;
    }

    // Phuong thuc nhap thong tin khach hang
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ho ten chu ho: ");
        this.hoTenChuHo = scanner.nextLine();

        System.out.print("Nhap so nha: ");
        this.soNha = scanner.nextLine();

        System.out.print("Nhap ma so cong to: ");
        this.maSoCongTo = scanner.nextLine();
    }

    // Phuong thuc hien thi thong tin khach hang
    public void hienThiThongTin() {
        System.out.println("=== THONG TIN KHACH HANG ===");
        System.out.println("Ho ten chu ho: " + hoTenChuHo);
        System.out.println("So nha: " + soNha);
        System.out.println("Ma so cong to: " + maSoCongTo);
    }

    @Override
    public String toString() {
        return "KhachHang{" +
                "hoTenChuHo='" + hoTenChuHo + '\'' +
                ", soNha='" + soNha + '\'' +
                ", maSoCongTo='" + maSoCongTo + '\'' +
                '}';
    }
}