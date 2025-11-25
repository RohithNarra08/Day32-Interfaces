package com.interfaces;

public class VlcPlayer implements AdvancedMediaPlayer {

	@Override
	public void playvlc(String fileName) {
		System.out.println("Player VLC File:"+fileName);		
	}

	@Override
	public void playMP4(String fileName) {
		// TODO Auto-generated method stub
		
	}

}
