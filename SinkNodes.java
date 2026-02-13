public class SinkNodes {
	public static void main(String args[]) {
		int[][] arr = {
			{0, 1, 1, 0, 1},
			{0, 0, 0, 1, 0},
			{0, 0, 0, 1, 1},
			{0, 0, 0, 0, 0},
			{0, 0, 0, 0, 0}};
		int n = arr.length;
		int count = 0;
		for (int i=0; i<n; i++) {
			boolean val = true;
			for (int j=0; j<n; j++) {
				if (arr[i][j]==1) {
					val = false;
					break;
				}
			}
			if (val) count++;
		}
		System.out.println(count);
	}
}