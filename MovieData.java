package myfirstcorejavaproject;

public class MovieData {
	String movieName;
	int releasedYear;
	int ticketPrice;
	
	public static void main(String[] args) {
		
		
		MovieData m1 = new MovieData();
		
		m1.movieName="Korean Kanakaraju";
		m1.releasedYear=2026;
		m1.ticketPrice=250;
		
		System.out.println("Movie Name: "+m1.movieName);
		System.out.println("Released year: "+m1.releasedYear);
		System.out.println("Ticket Price: "+m1.ticketPrice);
		
		System.out.println();
		
		MovieData m2=new MovieData();
		m2.movieName="Viswanath and Sons";
		m2.releasedYear=2026;
		m2.ticketPrice=259;
		
		System.out.println("Movie Name: "+m2.movieName);
		System.out.println("Released year: "+m2.releasedYear);
		System.out.println("Ticket Price: "+m2.ticketPrice);
		
		System.out.println();
		
		MovieData m3=new MovieData();
		m3.movieName="DC";
		m3.releasedYear=2026;
		m3.ticketPrice=250;
		
		System.out.println("Movie Name: "+m3.movieName);
		System.out.println("Released year: "+m3.releasedYear);
		System.out.println("Ticket Price: "+m3.ticketPrice);
	}

}
