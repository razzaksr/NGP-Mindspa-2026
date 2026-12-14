import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Comparator;
class QueueDemo{
	public static void main(String[] arr){
		ArrayDeque que=new ArrayDeque();
		que.offer("Razak");que.offer(12);
		que.offer(true);	que.offer(4.6);
		System.out.println(que);
		que.poll();
		System.out.println(que);
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		pq.add(67);pq.add(26);
		pq.add(31);pq.add(77);
		pq.add(6);pq.add(21);
		PriorityQueue<Integer> maxPq = new PriorityQueue<Integer>(Comparator.reverseOrder());
		maxPq.addAll(pq);

		pq.poll();
		System.out.println(pq);
		maxPq.poll();
		System.out.println(maxPq);
	}
}