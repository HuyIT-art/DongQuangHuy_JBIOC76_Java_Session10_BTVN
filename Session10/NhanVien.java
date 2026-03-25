package Session10;

public abstract class NhanVien {
    protected String maNV;
    protected String hoTen;

    public NhanVien(String maNV, String hoTen) {
        this.maNV = maNV;
        this.hoTen = hoTen;
    }

    //Phương thức trừu tượng
    public abstract double tinhLuong();

    public void hienThiThongTin() {
        System.out.println("Mã: " + maNV + " |Tên: " + this.hoTen +
                "| Lương: " + this.tinhLuong() + "VNĐ");
    }

    public class NhanVienChinhThuc extends NhanVien {
        private double luongCoBan;
        private double heSoLuong;

        public NhanVienChinhThuc(String manv, String hoten, double luongcoban, double hesoluong) {
            super(manv, hoten);
            this.luongCoBan = luongcoban;
            this.heSoLuong = hesoluong;
        }

        @Override
        public double tinhLuong() {
            return luongCoBan * heSoLuong;
        }
    }

    public class NhanVienThoiVu extends NhanVien {
        private int gioLamViec;
        private double luongMoiGio;

        public NhanVienThoiVu(String manv, String hoten, int giolamviec, double luongmoigio) {
            super(manv, hoten);
            this.gioLamViec = giolamviec;
            this.luongMoiGio = luongmoigio;
        }

        @Override
        public double tinhLuong() {
            return gioLamViec * luongMoiGio;
        }
    }
}
