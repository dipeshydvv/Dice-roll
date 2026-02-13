

public class recursion {
    static int test(int n){
        if(n==0){
            return 1;
        }
       int a =n+ test(n+5);
       return a;
    }
    public static void main(String[] args) {
        System.out.println(test(5));
    }
}
public class recursion {

    public static void main(String[] args) {
        System.out.println(test(5));
    }
    
    static int test(int n){
        if(n==0){
            return 0;
        }
    return n* test(n-1);

    }
}
public class PrintByFive {

    static int print(int n) {
        if (n >50) {
            return 1; 
        }
        System.out.println(n + " ");
        return print(n + 5);
    }

    public static void main(String[] args) {
        print(5);
    }
}
