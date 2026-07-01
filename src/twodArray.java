void main() {

    int[][] brr = {
            {1, 2},
            {2, 3, 4, 5},
            {3, 4, 4, 5, 6, 7},
            {4}
    };

    int rowLength = brr.length;
    for (int rowIndex = 0; rowIndex <= rowLength - 1; rowIndex++) {
        int colLength = brr[rowIndex].length;
        for (int colIndex = 0; colIndex <= colLength - 1; colIndex++) {
            IO.print(brr[rowIndex][colIndex] + " ");
        }
    }
    IO.println();
}
