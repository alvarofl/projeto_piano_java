package com.example.piano;
import com.example.piano.core.Piano;
import com.example.piano.sound.MidiPlayer;
import com.example.piano.ui.ConsoleUI;



public class Main {
        public static void main(String[]args) throws  InterruptedException {

        var player = new MidiPlayer();
        var piano = new Piano(player);
        var ui = new ConsoleUI(piano);
        ui.start();
        }
}