package org.polymorphism;


class Camera
{
	void click()
	{
		System.out.println("Clicking Normal Photo");
	}
}

class PortraitCamera extends Camera
{
	void click()
	{
		System.out.println("Clicking Portrait Photo");
	}
}

class NightModeCamera extends Camera
{
	void click()
	{
		System.out.println("Clicking Night Mode Photo");
	}
}

public class MethodOverriding 
{

	public static void main(String[] args) 
	{
		Camera c = new Camera();
		c.click();
		
		c = new PortraitCamera();
		c.click();
		
		c = new NightModeCamera();
		c.click();
		
	}

}
