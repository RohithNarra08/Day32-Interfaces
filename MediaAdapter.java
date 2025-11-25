package com.interfaces;

public class MediaAdapter implements MediaPlayer {
	private AdvancedMediaPlayer advancedplayer;
	public MediaAdapter (String audio) {
		if(audio.equalsIgnoreCase("Vlc")) {
		advancedplayer =new VlcPlayer();
		}else {
			if(audio.equalsIgnoreCase("MP4")) {
				advancedplayer=new PlayerMP4();
			}
		}
	}
	@Override
	public void AudioPLayer(String audio, String fileName) {
		if(audio.equalsIgnoreCase("Vlc")) {
			advancedplayer.playvlc(fileName);
			}else {
				if(audio.equalsIgnoreCase("MP4")) {
					advancedplayer.playMP4(fileName);
				}
			}
				
	}
			
}


