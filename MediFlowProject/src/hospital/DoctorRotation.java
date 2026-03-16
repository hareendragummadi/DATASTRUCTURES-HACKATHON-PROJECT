package hospital;

public class DoctorRotation {

	
	 String doctors[]={"Dr Ravi","Dr Sita","Dr Kumar"};

	    int index=0;

	    void nextDoctor(){
	        System.out.println("Doctor : "+doctors[index]);
	        index=(index+1)%doctors.length;
	    }
}
