void main() {
    Scanner in = new Scanner(System.in);
    int n = in.nextInt();
    boolean ans = isPrime(n);
    IO.println(ans);
}

static boolean isPrime(int n) {
    if (n <= 1) {
        return false;
    }
    int c = 2;
    while (c * c <= n) {
        if (n % c == 0) {
            return false;
        }
        c++;
    }
    return c * c > n;
}
