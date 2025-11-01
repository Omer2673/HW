// Splits a restaurant bill evenly among three diners.
public class Bill3 {
	public static void main(String[] args) {
	// To get you started, here is the first line in the program:
	    String name1 = args[0];
		String name2 = args[1];
		String name3 = args[2];
		int bill = Integer.parseInt(args[3]);
		Double amount = Math.ceil(bill/3.0);
		System.out.println("dear " + name3 +" " + name2 + "and " +name1 + " :pay " +amount + " shekels each");
	    // Replace this comment with the rest of your code   
	}
}



