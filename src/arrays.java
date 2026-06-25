

import java.util.Scanner;

public class arrays {
//    static void main(){
//        int arr[] = {5,6,6,9,8};
//        int n = arr.length;
//
//        for(int val: arr){
//            System.out.println(val);
//        }
//    }

    //    Taking an input in array
    static void main() {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        int n = arr.length;

        for (int i = 0; i <= n - 1; i++) {
            System.out.print("enter a input");
            arr[i] = sc.nextInt();
        }

        for (int val : arr) {
            System.out.println(val);
        }
    }
}
