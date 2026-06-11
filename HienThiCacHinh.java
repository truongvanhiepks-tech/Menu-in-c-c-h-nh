import java.util.Scanner;
public class HienThiCacHinh {
    public static void main(String[] args ){
        int luaChon =-1;
        while(luaChon !=0){
            Scanner scanner = new Scanner(System.in);
            System.out.println("1.in hình vuông");
            System.out.println("2.In hình tam giác vuông, có cạnh góc vuông ở botton-left");
            System.out.println("3.Tam giác vuông top-left");
            System.out.println("0.Thoát");
            System.out.println("Nhập lựa chọn");
            luaChon = scanner.nextInt();;
            switch (luaChon){
                case 1:
                    System.out.println("Nhập Kích Thước");
                    int kichThuoc = scanner.nextInt();
                    for(int i = 0;i < kichThuoc;i++){
                        for(int j = 0;j < kichThuoc;j++){
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;
                case 2:
                    System.out.println("Nhập Kích Thước");
                    int kichThuocTamGiac= scanner.nextInt();
                    for(int i = 0;i < kichThuocTamGiac;i++){
                        for(int j = 0;j <= i;j++){
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("Nhập Kích Thước");
                    int kichThuocTamGiacCoCanhGocVuong= scanner.nextInt();
                    for(int i = kichThuocTamGiacCoCanhGocVuong;i > 0;i--){
                        for(int j = 0;j < i;j++){
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Nhập số k hợp lệ");

                }
            }

        }
    }
