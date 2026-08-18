package myfirstcorejavaproject;

public class LibraryBook {

	int bookId;
	String bookTitle;
	String authorName;
	int availableCopies;
	String libraryName;
	String librarianName;

	public static void main(String[] args) {
		LibraryBook lb1 = new LibraryBook();

		lb1.bookId = 101;
		lb1.bookTitle = "Java Full stack";
		lb1.authorName = "James Gosling ";
		lb1.availableCopies = 50;
		lb1.libraryName = "Indian Library";
		lb1.librarianName = "Ravi";

		LibraryBook lb2 = new LibraryBook();

		lb2.bookId = 102;
		lb2.bookTitle = "Java Full stack with AI";
		lb2.authorName = "James Gosling ";
		lb2.availableCopies = 50;
		lb2.libraryName = "Indian Library";
		lb2.librarianName = "Ravi";

		
		lb1.changeLibrarian("Suresh");
		lb1.displayBookDetails();
		System.out.println();
		lb2.displayBookDetails();
		System.out.println();
		lb1.displayLibraryDetails();
		System.out.println();
		lb1.displayLibraryDetails();
	}

	void displayBookDetails() {
		System.out.println("BookID: " + bookId);
		System.out.println("Book Title: " + bookTitle);
		System.out.println("Author Name: " + authorName);
		System.out.println("Available Copies: " + availableCopies);

	}

	void displayLibraryDetails() {
		System.out.println("Library Name:" + libraryName);
		System.out.println("Librarian Name:" + librarianName);
	}
	
	void changeLibrarian(String LibrarianName) {
	    librarianName = LibrarianName;
	}

}
