import java.util.Scanner;

public class HW4 {
    static void main() {
        int canh1,canh2,canh3;
        Scanner sc = new Scanner(System.in);
        canh1 = sc.nextInt();

        canh2 = sc.nextInt();

        canh3 = sc.nextInt();

        if(canh1 + canh2 <= canh3 || canh1 + canh3 <= canh2 || canh2 + canh3 <= canh1) {
            System.out.println("Ba canh khong tao thanh tam giac");
            return;
        }

        if(canh1 == canh2 && canh2 == canh3)
            System.out.println("Day la tam giac deu");
        else if (canh1 == canh2 || canh2 == canh3 || canh1 == canh3)
            System.out.println("Day la tam giac can");
        else if (Math.pow(canh1,2) == (Math.pow(canh2,2)+Math.pow(canh3,2)) ||
                Math.pow(canh2,2) == (Math.pow(canh1,2)+Math.pow(canh3,2)) ||
                Math.pow(canh3,2) == (Math.pow(canh2,2)+Math.pow(canh1,2))
                )
            System.out.println("Day la tam giac vuong");
        else System.out.println("Day la tam giac thuong");
    }
}
