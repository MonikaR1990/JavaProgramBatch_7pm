package org.string;

public class String1 
{
	
	
	
	
	public static void main(String[] args) 
	{
		String name = "Raghu"; //Combinationation of Characters
		
		String id = "7687687";
		
		String check = "   ";
		
		char ch1 = '\u0061';
		
		String s = "\u0061\u0062\u0063";
		
		
		
		System.out.println(s);
		
		
		String s1 = "Java"; //because String is immutable
		
		String s2 = s1.concat(" World");
		
		String s3 = s1.replace("Java", "Python");
		
		System.out.println(s1);
		
		System.out.println(s2);
		
		System.out.println(s3);
		
		String s4 = s2.replace("Java", "Python");
		
		System.out.println(s4);
		
		String s5 = "Java";  //s5+World;
		
		String s6 = "Java";
		
		
		//s5 = s5 + " World";
		
		String s7 = new String("Java");
		
		String s8 = new String("Java");
		
		System.out.println(s5==s6); //true
		
		System.out.println(s7==s8);  //false //It compare the memory address
		
		System.out.println(s7.equals(s8)); //true //Its compare the content of the String
		
		String s9 = "Hello";
		
		String s10 = new String("Hello");
		
		System.out.println(s9==s10); //false
		
		System.out.println(s9.equals(s10)); //true 
		
		String s11 = "Java World";
		
		String s12 = "java world";
		
		System.out.println(s11.length()); //10
		
		System.out.println(s11.charAt(2));
		
		System.out.println(s11==s12);
		
		System.out.println(s11.equals(s12));
		
		System.out.println(s11.equalsIgnoreCase(s12));
		
		System.out.println(s11.toUpperCase()); //JAVA WORLD
		
		System.out.println(s11.toLowerCase());
		
		System.out.println(s11.startsWith("Java"));
		
		System.out.println(s11.endsWith("World"));
		
		
		String s13 = "Selenium";
		
		System.out.println(s13.substring(0,4)); //End Index excluded.
		
		String s14 = "banana";
		
		System.out.println(s14.indexOf('a')); //1
		
		System.out.println(s14.lastIndexOf('a')); //5
		
		
		String s15 = "Java is hard";
		
		System.out.println(s15.replace("hard", "simple")); //Java is simple
		
		System.out.println(s15); //Java is hard
		
		s15 = s15.replace("hard", "simple");
		
		System.out.println(s15);
		
		
		String s16 = "Java, Python, Testing, Selenium";
		
		String[] arr = s16.split(",");
		
		for(String language :arr)
		
		{
			System.out.println(language);
		}
		
		

		
		
		
		
		
		
		
		
		
		String acc1 = "4545335454545";
		String acc2 = "878789798798787";
		
		if(acc1.length()==acc2.length())   //(10==20)
		{
			System.out.println("Same length");
		}
		else
		{
			System.out.println("Different length");
		}
		
		
		
		
	}
}
