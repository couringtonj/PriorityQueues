//package PriorityQueue;

import java.util.PriorityQueue;

public class queue1 {
    public static void main(String[] args) {
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.add("Virginia");
        pq.add("Texas");
        pq.add("Maryland");
        pq.add("New York");

        System.out.println("Priority Queue: " + pq);

      
        for(int i=0;i<pq.size();i++){
            System.out.println(pq.poll());
        }   
        
        
    }
}
