package hospital;

import java.util.Stack;

public class AppointmentUndo {
	Stack<String> stack = new Stack<>();

    void addAppointment(String a){
        stack.push(a);
    }

    void undo(){
        System.out.println("Undo : "+stack.pop());
    }
}
