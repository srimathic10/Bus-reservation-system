package busreservation;
import java.util.*;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class booking {
	String passengername;
	int busno;
    Date date;
    
    booking(){
    	Scanner sc=new Scanner(System.in);
    	System.out.println("enter passenger name:");
    	passengername = sc.next();
    	System.out.println("enter bus no:");
    	busno = sc.nextInt();
    	System.out.println("enter date dd-mm-yyyy");
    	String dateinput= sc.next();
    	SimpleDateFormat dateformat =new SimpleDateFormat("dd-MM-yyyy");
    	
    	try {
			date = dateformat.parse(dateinput);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    public boolean isAvailable(ArrayList<booking> bookings, ArrayList<bus> buses) //it passes the reference
    {
    	int capacity = 0;
    	for(bus a:buses) {
    		if(a.getbusno()==busno);
    		    capacity=a.getcapacity();
    	}
    	int booked= 0;
    	for(booking c:bookings) {
    		if(c.busno ==busno &&  c.date.equals(date));
    		booked++;
    	}
    
    return booked < capacity ? true : false;
}
}


