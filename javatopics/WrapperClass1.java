
package org.javatopics;

public class WrapperClass1 
{
	
	

	public static void main(String[] args) 
	{
		//boxing --> primitive datatype --> wrapper class object
		
		int a = 10; //primitive data
		Integer b = Integer.valueOf(a);
		System.out.println(b); //10 changed as object
		
		//unboxing -->Wrapper class object --> primitive data type
		
		int c = b.intValue();
		System.out.println(c);
		
		
		//Autoboxing (java latest 1.5+) primitive -> wrapper object
		
		int x = 100; //p
		
		Integer y = x; //o
		
		System.out.println(y); //o
		
		//Auto-unboxing //wrapper object --> primitive
		
		int z = y; 
		
		System.out.println(z);
		
		
		String id = "1235"; //String
		
		Integer newId = Integer.valueOf(id); //object
		
		System.out.println(newId); 

		
		int newId2 = newId.intValue(); //int primitive
		
		
		System.out.println(newId2);
		
		String str1 = "3456"; //string
		
		
		int str2 = Integer.parseInt(str1); //int
		
		System.out.println(str2);
		
		String str3 = "230.50"; //string
		
		Double str5 = Double.valueOf(str3); //object DOuble
		
		
		double str4 = Double.parseDouble(str3); //Primitive double
		
		System.out.println(str4);
		
		
	/*	
		| Primitive | Wrapper Class |
		| --------- | ------------- |
		| byte      | Byte          |
		| short     | Short         |
		| int       | **Integer**   |
		| long      | Long          |
		| float     | Float         |
		| double    | Double        |
		| char      | **Character** |
		| boolean   | Boolean       | */


	}

}
