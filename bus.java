package busreservation;

public class bus {
	private int busno;
	private boolean ac;
	private int capacity;//get and set methods for instance variable because it is private
	
	bus(int no,boolean ac,int cap)
	{
		this.busno = no;
		this.ac = ac;
		this.capacity = cap;
	}
	
   public int getbusno() {
	   return busno;
   }
   public boolean getac() {
	   return ac;
   }
   public int getcapacity(){//accessor method - get
	   return capacity;
   }
   
   public void setac(boolean val) {
	   ac =val;
   }
   public void setcapacity(int cap) {//mutator  method - set
	   capacity=cap;
   }
   public void displaybusinfo(){
	   System.out.println("Bus no:  "+busno+ "  AC:  "+ ac + "  Total capacity:  " +capacity);
	   
   }
}
