package sort;

import java.util.*;
public class Main {
	public static void main(String[] args) {
		//Scanner in = new Scanner(System.in);
		//int a = in.nextInt();
		//System.out.println(a);

		Node nodeA = new Node(0);
		Node nodeB = new Node(1);
		Node nodeC = new Node(2);
		Node nodeD = new Node(3);
		nodeA.next = nodeB;
		nodeC.next = nodeD;
		Node ans = hasIntersection(nodeA, nodeC);
		if (null != ans) {
			System.out.println(ans.val);
		} else {
			System.out.println("null");
		}
	}

	private static class Node {
		int val;
		Node next;
		public Node(int val) {
			this.val = val;
		}
	}

	public static Node hasIntersection(Node nodeA, Node nodeB) {
		Set<Node> searched = new HashSet();
		while (null != nodeA) {
			searched.add(nodeA);
			nodeA = nodeA.next;
		}
		while (null != nodeB) {
			if (searched.contains(nodeB)) {
				return nodeB;
			}
			nodeB = nodeB.next;
		}
		return null;
	}
}