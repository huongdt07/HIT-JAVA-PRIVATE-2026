public class test {
    public static void main(String[] args) {
        try{
            int quanlity = Integer.parseInt("5");
            System.out.println("Đã đoc xong số lượng"+quanlity);
        }catch(NumberFormatException e){
            System.out.println("So luong la so nguyen");
        }finally {
            System.out.println("Ket thuc luot nhap");
        }

    }
}
