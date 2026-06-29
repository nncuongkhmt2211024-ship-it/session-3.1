import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Tên khách hàng: ");
        String tenKhachHang = sc.nextLine();

        System.out.print("Tên sản phẩm: ");
        String tenSanPham = sc.nextLine();

        System.out.print("Giá sản phẩm: ");
        double gia = Double.parseDouble(sc.nextLine());

        System.out.print("Số lượng mua: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Thẻ thành viên (true/false): ");
        boolean theThanhVien = Boolean.parseBoolean(sc.nextLine());

        // Tính toán
        double thanhTien = gia * soLuong;
        double giamGia = theThanhVien ? thanhTien * 0.10 : 0;
        double tienVAT = (thanhTien - giamGia) * 0.08;
        double tongTien = thanhTien - giamGia + tienVAT;

        // In kết quả
        System.out.println("\n========== HÓA ĐƠN ==========");
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Sản phẩm:  " + tenSanPham);
        System.out.printf("Giá: %.0f VNĐ%n", gia);
        System.out.println("Số lượng: " + soLuong);
        System.out.printf("Thành tiền: %.0f VNĐ%n", thanhTien);
        System.out.printf("Giảm giá %.0f%n", giamGia);
        System.out.printf("Tiền VAT: %.0f%n", tienVAT);
        System.out.printf("Tổng tiền thanh toán: %.0f VNĐ%n", tongTien);
        System.out.println("==============================");

        sc.close();
    }
}