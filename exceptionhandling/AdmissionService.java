package org.exceptionhandling;

public class AdmissionService 
{
	public void verifyStudentDocs(boolean hasMarkSheet, boolean hasTC, boolean hasAadhar) throws DocumentMissingException
	{
		if(!hasMarkSheet) //!false  ==> true !true ==> false
		{
			throw new DocumentMissingException("12th MarkSheet is Missing");
		}
		if(!hasTC)
		{
			throw new DocumentMissingException("TC is Missing");
		}
		if(!hasAadhar)
		{
			throw new DocumentMissingException("Aadhar copy is Missing");
		}
		
		System.out.println("All documents are verified. students eligible for admission");
		
	}
}
