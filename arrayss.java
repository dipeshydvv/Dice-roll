class arrayss{
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
    }   
}
//soert
import java.util.*;
class arrayss{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numbers = new int[5];
for (int i = 0; i < numbers.length; i++) {
    numbers[i]=sc.nextInt();
  
}

for (int i = 0; i < numbers.length; i++) {
for (int j = i+1; j < numbers.length; j++){
   if(numbers[i]<numbers[j]){
    int temp=numbers[i];
    numbers[i]=numbers[j];
    numbers[j]=temp;
}
}
System.out.println(numbers[i]);

}

}
    } 
    //sort 2
    import java.util.*;
class arrayss{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numbers = new int[5];
for (int i = 0; i < numbers.length; i++) {
    numbers[i]=sc.nextInt();
}

for (int i = 0; i < numbers.length-1; i++) {

System.out.println(numbers[i]);
}
    }   
}
import java.util.*;
class arrayss{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr = new int[5];
for (int i = 0; i < arr.length; i++) {
    arr[i]=sc.nextInt();
}
int small=-1;
int second=-1;
for(int i=0;i<5;i++){
    if(arr[i]<small||small==-1){
        second=small;
        small=arr[i];
    }
    else if(arr[i]<second||second==-1){
        second=arr[i];
    }
    
    
}
System.out.println(small+" "+second);
}
}