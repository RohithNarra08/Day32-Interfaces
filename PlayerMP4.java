package com.interfaces;

public class PlayerMP4 implements AdvancedMediaPlayer{

	@Override
	public void playvlc(String fileName) {
		//PlayerMP4 doesnt support vlc in this example
		
	}

	@Override
	public void playMP4(String fileName) {
		System.out.println("Playing MP4 File: "+fileName );
		
	}

}
