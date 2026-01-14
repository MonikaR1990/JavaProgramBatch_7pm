package org.exceptionhandling;

public class CollegeApp {

	public static void main(String[] args) throws DocumentMissingException 
	{
		AdmissionService as = new AdmissionService();
		
		try
		{
		as.verifyStudentDocs(false, true, true);
		}
		catch(DocumentMissingException e)
		{
			System.out.println(e);
		}
		System.out.println("JCET Collage Welcomes You");
		
		
	}

}
