package busreservation;
import java.util.Scanner;
import java.util.ArrayList;
public class busdemo {

	public static void main(String[] args) {
		
		ArrayList<bus> buses = new ArrayList<bus>();
		ArrayList<booking> bookings = new ArrayList<booking>();
		
		buses.add(new bus(1,true,1));
		buses.add(new bus(2,false,50));
		buses.add(new bus(3,true,50));
		buses.add(new bus(4,false,55));
		
		int userOpt =1 ;
		Scanner sc=new Scanner(System.in);
		
		for(bus b:buses) {
			b.displaybusinfo();
		}
		while(userOpt==1)
		{
		System.out.println("enter 1 to book and 2 to exit");
		userOpt = sc.nextInt();
		if(userOpt==1)
		{
			booking bkg =new booking();
			if(bkg.isAvailable(bookings, buses))
			{
				bookings.add(bkg);
				System.out.println("your booking is confirmed");
			}
			else {
				System.out.println("sorry bus is full. Try another bus or date");
			}
		}
		}
	
	}
}
