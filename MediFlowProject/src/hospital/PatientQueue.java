package hospital;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {

	Queue<String> queue = new LinkedList<>();

    void addPatient(String name){
        queue.add(name);
    }

    void treatPatient(){
        System.out.println("Treating : "+queue.poll());
    }

    void showQueue(){
        System.out.println(queue);
    }
}
