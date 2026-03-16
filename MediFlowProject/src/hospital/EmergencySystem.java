package hospital;

import java.util.PriorityQueue;

public class EmergencySystem {

	 PriorityQueue<Integer> severity = new PriorityQueue<>();

	    void addPatient(int level){
	        severity.add(level);
	    }

	    void treat(){
	        System.out.println("Emergency Level : "+severity.poll());
      }
 }
