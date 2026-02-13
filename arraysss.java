public class arraysss {
    public static void main(String[] args) {
        int[] arr={2,3,4,5};
        int max=arr[0];
        for(int i=1;i<3;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.err.println(max);
    }
}
public class arraysss {
    public static void main(String[] args) {
        int[] arr={2,3,4,5};
        int max=arr[0];
        for(int nums:arr){
            if(nums>max){
                max=nums;
            }
        }
        System.err.println(max);
    }
}