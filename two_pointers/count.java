public class count {

    public static void main(String[] args) { 
        int[][] arr = {
            {2, 3, 4},
            {3, 4, 5},
            {4,6,7}
        };
        int target = 4;
        int row = 0;
        int col = arr[0].length - 1;
        int count = 0;
        while (row < arr.length && col >= 0) {
            if (arr[row][col] == target) {
                count++;
                row++;// move down
                col--;// move left
            }
            else if (arr[row][col] > target) {
                col--;
            }
            else {
                row++;
            }
        }
        System.out.println("Count = " + count);
        System.err.println(""+arr[0][-1]); 
    }
}