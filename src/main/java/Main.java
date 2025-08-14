import service.Hien;

import java.util.Scanner;

public class Main {
    public static final String TEN_HOC_SINH = "Nguyen My service.Hien";

    public static void main(String[] args) {

        //short, int, long, boolean, double, float, byte, char
        //Không bao giờ có null
        int a = 1;
        int b = 2;
        long l = a+b;

        long a1 = 5;
        long a2 = 10;
        int a3 = (int)(a1+a2);

        double e = 1.2d;
//        float abc = e;
        float f = 1.2f;
        boolean bool = true;//false
        char ch = 'a';



        //Toan tu tinh toan
        //+, -, *, /, %
        int c = a + b;
        System.out.println(c);

        //Toan tu so sanh
        //== != >= <= > < => true/false
        System.out.println(a != b);

        //Toan tu ket hop
        // && , ||, !

        //Integer, Long, Short, Boolean,  Byte, String, Float, Double, BigDecimal
        //Có thể null
        //Integer b = 2;
        //1 - Địa chỉ ô nhớ
        //2 - Giá trị
        String st = new String("abc");
        String st2 = "abc";
        System.out.println(st == st2); //=> false
        System.out.println(st.equals(st2)); //=> true
        // false && true => false
        // true && true => true
        // false && false => false

        // false || false => false
        // true || false => true
        // true || true => true
        System.out.println(st == st2 && st.equals(st2));



        hamMoi();
    }

    public static void hamMoi(){
        Scanner sc = new Scanner(System.in);
        int bien;
        bien = sc.nextInt();
        System.out.println(bien);
    }

    public void hamMoi2(){
        Scanner sc = new Scanner(System.in);
        int bien;
        sc.nextInt();
    }

    //Access modifier => Pham vi truy cap
    //public: Tat ca moi noi
    //protected: Class con, Cung package
    //default: Cung package
    //private: Chi ban than
}
