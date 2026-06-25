void main() {
    int[] array = {10, 20, 43, 50, 95};
    int sum = 0;

    for (int value : array) {
        sum += value;
    }
    IO.println(sum);
}
