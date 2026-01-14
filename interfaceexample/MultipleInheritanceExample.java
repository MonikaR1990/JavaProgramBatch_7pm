package org.interfaceexample;

interface Camera
{
	void takephoto();
	
}

interface MusicPlayer
{
	void playMusic();
	
}

class SmartPhone implements MusicPlayer, Camera
{

	@Override
	public void takephoto() 
	{
		System.out.println("Photo Captured");
		
	}

	@Override
	public void playMusic() 
	{
		System.out.println("Play Music");
		
	}
	
}

public class MultipleInheritanceExample 
{

	public static void main(String[] args) 
	{
		SmartPhone sp = new SmartPhone();
		sp.takephoto();
		sp.playMusic();

	}

}
