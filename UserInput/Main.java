import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main{
    public static void main(String[] args) throws NumberFormatException, IOException {
        System.out.println("Enter the number");


        InputStreamReader in = new InputStreamReader(System.in);
        System.out.println("1");
        BufferedReader bf = new BufferedReader(in);
        System.out.println("2");
        int num = Integer.parseInt(bf.readLine());

        System.out.println("Number is " +num);

    }
}