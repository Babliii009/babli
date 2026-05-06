import java.io.File;
import java.io.IOException;

class Main{
    static void main(String[] args) {
        File obj=new File("babli.txt");
        try {
            int x=10/0;
        } catch (ArithmeticException e) {
            System.out.println(e);
        }
        for (int i = 0; i < i; i++) {
            System.out.println(i);
        }
    }
}