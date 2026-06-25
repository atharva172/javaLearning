public class arraySum {
    static void main(){
        int array[] = {10,20,43,50,95};
        int sum = 0;
        int n = array.length;

        for(int i = 0; i < n; i++){
            int value = array[i];
            sum += value;
        }
        System.out.println(sum);
    }
}
