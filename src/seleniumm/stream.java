package seleniumm;

import java.util.ArrayList;

public class stream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> names=new  ArrayList<String>();
		names.add("ayush");
		names.add("abhishek");
		names.add("yash");
		names.add("bhavya");
		
		long c=names.stream().filter(s->s.startsWith("a")).count();
		System.out.print(c);

	}

}
