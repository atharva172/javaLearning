//    Taking an input in array
void main() {
    int[] arr = new int[5];
    Scanner sc = new Scanner(System.in);
    int n = arr.length;

    for (int i = 0; i <= n - 1; i++) {
        IO.print("enter a input");
        arr[i] = sc.nextInt();
    }

    for (int val : arr) {
        IO.println(val);
    }
}
