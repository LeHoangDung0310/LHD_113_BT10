public class TestProgram {
    public static void main(String[] args) {
        System.out.println("=== TEST CAC LOP DA TAO ===");
        
        // Test lop KhachHang
        System.out.println("\n1. Test lop KhachHang:");
        KhachHang kh = new KhachHang("Nguyen Van A", "123 Nguyen Trai", "CT001");
        kh.hienThiThongTin();
        
        // Test lop BienLai
        System.out.println("\n2. Test lop BienLai:");
        BienLai bl = new BienLai(kh, 100, 150);
        bl.hienThiThongTin();
        
        // Test tinh tien dien
        System.out.println("\n3. Test cong thuc tinh tien:");
        System.out.println("Chi so cu: 100");
        System.out.println("Chi so moi: 150");
        System.out.println("So dien su dung: " + (150 - 100) + " kWh");
        System.out.println("So tien phai tra: " + bl.getSoTienPhaiTra() + " VND");
        System.out.println("Cong thuc: (150 - 100) * 750 = " + ((150 - 100) * 750) + " VND");
        
        System.out.println("\n=== TEST HOAN THANH ===");
    }
}