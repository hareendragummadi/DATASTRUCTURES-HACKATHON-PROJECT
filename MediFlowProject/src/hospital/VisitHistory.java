package hospital;

import java.util.LinkedList;

public class VisitHistory {

	LinkedList<String> history = new LinkedList<>();

    void addVisit(String visit){
        history.add(visit);
    }

    void showHistory(){
        System.out.println(history);
    }
	
}
