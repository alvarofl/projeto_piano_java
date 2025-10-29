package com.example.piano.sound;

import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Synthesizer;

public class MidiPlayer implements SoundPlayer {

    @Override
    public void playNote(int note, int velocity, int durationMs) {
        try (Synthesizer synth = MidiSystem.getSynthesizer()) {
            synth.open();

            //  Pega os canais do sintetizador
            MidiChannel[] channels = synth.getChannels();

            
            channels[0].programChange(0);

            //  Toca a nota
            channels[0].noteOn(note, velocity);
            Thread.sleep(durationMs);
            channels[0].noteOff(note);

        } catch (Exception e) {
            System.err.println("Erro ao tocar nota: " + e.getMessage());
        }
    }
}
