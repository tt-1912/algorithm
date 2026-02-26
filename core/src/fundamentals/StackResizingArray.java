package fundamentals;

import java.util.Iterator;

public class StackResizingArray<Item> implements Iterable<Item> {
	private Item[] a = (Item[]) new Object[1];
	private int n = 0;
	public boolean isEmpty() { return n==0;}
	public int size() { return n; }

	private void resize(int targetSize) {
		Item[] temp = (Item[]) new Object[targetSize];
		for (int i = 0; i < n; ++i) temp[i] = a[i];
		a = temp;
	}

	private void push(Item item) {
		if (n == a.length) resize(n * 2);
		a[n++] = item;
	}

	public Item pop() {
		Item item = a[--n];
		a[n] = null;
		if (n > 0 && n < a.length / 4) resize(a.length / 2);
		return item;
	}

	public static void main(String[] args) {
		StackResizingArray stackResizingArray = new StackResizingArray<Integer>();
		int n = 5;
		for (int i = 0; i < n; ++i) {
			stackResizingArray.push(i);
		}
		for (Integer integer : (Iterable<Integer>) stackResizingArray) {
			System.out.println(integer);
		}
		for (int i = 0; i < n; ++i) {
			int top = (int) stackResizingArray.pop();
			assert top == n - i - 1;
		}
	}

	private class StackResizingArrayIterator implements Iterator<Item> {
		private int i = n;
		@Override
		public boolean hasNext() { return i > 0; }

		@Override
		public Item next() { return a[--i]; }
	}

	@Override
	public Iterator<Item> iterator() {
		return new StackResizingArrayIterator();
	}
}
