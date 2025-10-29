package com.example.piano.core;
    import  com.example.piano.sound.SoundPlayer;

public class Piano {
        private  final  SoundPlayer player;
            public Piano(SoundPlayer player) {
        this.player = player;
    }

    public void play(PianoKey key) {
        System.out.println("Tocando " + key.name());
        player.playNote(key.midiNote(), 100 , 600);
            
    }
}