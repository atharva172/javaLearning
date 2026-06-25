public class arrayMax {
    static void main(){
        int arr[] = {85,65,5,45,25};
        int max = arr[0];
        int n = arr.length;

        for(int i = 0; i < n; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
