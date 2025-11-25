package com.interfaces;

public class AudioPlayer implements MediaPlayer {
	MediaAdapter mediaAdapter;


	@Override
	public void AudioPLayer(String audio, String fileName) {
		if(audio.equalsIgnoreCase("MP3")) {
			System.out.println("Player MP3 file: "+fileName);
		}else {
			if(audio.equalsIgnoreCase("vlc") || audio.equalsIgnoreCase("MP4")) {
					mediaAdapter=new MediaAdapter(audio);
					mediaAdapter.AudioPLayer(audio,fileName);
		}else {
			System.out.println("Invalid Media"+audio+"Format not supported");
		}
		
	}
	
}
}
