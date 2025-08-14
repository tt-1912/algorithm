package sort;


public class QuickSort {
	public static void main(String[] args) {
		Integer[] a = new Integer[]{5,3,4,5,1,2};
		sort(a, 0, a.length - 1);
		for (Integer integer : a) {
			System.out.println(integer);
		}
	}
	public static void sort(Comparable[] a, int lo, int hi) {
		if (hi <= lo) return;
		int j = partition(a, lo, hi);
		sort(a, lo, j - 1);
		sort(a, j + 1, hi);
	}
	public static int partition(Comparable[] a, int lo, int hi) {
		Comparable v = a[lo];
		int i = lo;
		int j = hi + 1;
		while (true) {
			while (less(a[++i], v)) if (i == hi) break;
			while (less(v, a[--j])) if (j == lo) break;
			if (i >= j) break;
			swap(a, i, j);
		}
		swap(a, lo, j);
		return j;
	}

	public static boolean less(Comparable a, Comparable b) {
		return a.compareTo(b) < 0;
	}

	public static void swap(Comparable[] a, int x, int y) {
		Comparable temp = a[x];
		a[x] = a[y];
		a[y] = temp;
	}
}
