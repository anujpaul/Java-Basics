public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        int i=1;
        int j=0;
        int res =0;

        int arr[] = new int[4];

        try{
            j=20/i;
            res = arr[3];
            throw new AnujPaulException("Anuj exception is thrown.");
            
        }
        catch(ArithmeticException e){
            System.out.println("Caught Arithmetic exception");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bound exception has occured.");
        }
        catch(Exception e){
            System.out.println("Exception has occured." +e);
        }

        System.out.println("Result is " +j);

        System.out.println("Result is " +res);


    }
}
