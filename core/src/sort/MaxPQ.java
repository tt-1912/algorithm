package sort;

import static sort.QuickSort.less;
import static sort.QuickSort.swap;

public class MaxPQ<Key extends Comparable<Key>> {
	private Key[] pq;
	private int n = 0;

	public MaxPQ(int maxN) {
		pq = (Key[]) new Comparable[maxN + 1];
	}

	public boolean isEmpty() {
		return n == 0;
	}

	public int size() {
		return n;
	}

	public void insert(Key v) {
		pq[++n] = v;
		swim(n);
	}

	private void swim(int k) {
		while (k > 1 && less(pq[k/2], pq[k])) {
			swap(pq, k/2, k);
			k = k/2;
		}
	}

	public Key deleteMax() {
		Key max = pq[1];
		swap(pq, 1, n--);
		pq[n + 1] = null;
		sink(1);
		return max;
	}

	private void sink(int k) {
		while (2 * k <= n) {
			int j = 2 * k;
			if (j < n && less(pq[j], pq[j + 1])) j++;
			if (less(pq[j], pq[k])) break;
			swap(pq, k, j);
			k = j;
		}
	}
}
