package hospital;

import java.util.HashMap;
public class PatientDatabase {
	 HashMap<Integer,String> patients = new HashMap<>();

	    void addPatient(int id,String name){
	        patients.put(id,name);
	    }

	    void searchPatient(int id){
	        System.out.println("Patient : "+patients.get(id));
	    }
}


