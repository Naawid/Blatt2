package h3;

public class H3_main {
	public static void main(String[] args) {
		int i = 200;
		int j = 200;
		int k = -10;

		if (i > j) {
			if (i < 200) {
				if (j < 100) {
					k = 1;
				}
			}
		}

		if (i > j) {
			if (i > 200) {
				if (j < 100) {
					k = 2;
				}
			}
		}

		if (i > j) {
			if (j > 100) {
				if (j > 100) {
					k = 3;
				}
			}
		}

		if (i < j) {
			if (i < 200)
				if (j < 100) {
					k = 4;
				}
		}
	}
}