package h2;

public class H2_main {
	public static void main(String[] args) {
		int i = 59;
		int j = 239;
		int k = 947;
		int min = 1;
		int max = 2;

		if (i - j < 0 && i - k < 0) {
			min = i;
		}
		if (j - i < 0 && j - k < 0) {
			min = j;
		}
		if (k - i < 0 && k - j < 0) {
			min = k;
		}

		if (i - j > 0 && i - k > 0) {
			max = i;
		}
		if (j - i > 0 && j - k > 0) {
			max = j;
		}
		if (k - i > 0 && k - j > 0) {
			max = k;
		}
	}
}