package hospital;

public class OPDSchedule {

    String slots[] = new String[5];

    void book(int i,String name){
        slots[i]=name;
    }

    void show(){
        for(String s:slots)
        System.out.println(s);
    }
}
