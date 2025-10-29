package com.example.piano.ui;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import com.example.piano.core.Piano;
import com.example.piano.core.PianoKey;

public class ConsoleUI {

    private final Piano piano;

    public ConsoleUI(Piano piano) {
        this.piano = piano;
    }

    public void start() {
        try {
            Terminal terminal = TerminalBuilder.builder()
                    .system(true)
                    .build();

            terminal.enterRawMode(); 
            var reader = terminal.reader();

            System.out.println("=== Piano Console ===");
            System.out.println("Pressione A S D F G H J para notas. Pressione Q para sair.");

            while (true) {
                int ch = reader.read();
                char key = Character.toUpperCase((char) ch);

                if (key == 'Q') {
                    System.out.println("\nEncerrando...");
                    break;
                }
PianoKey pianoKey = switch (key) {
    case 'A' -> new PianoKey("C", 60);   // Dó
    case 'W' -> new PianoKey("C#", 61);  // Dó sustenido
    case 'S' -> new PianoKey("D", 62);   // Ré
    case 'E' -> new PianoKey("D#", 63);  // Ré sustenido
    case 'D' -> new PianoKey("E", 64);   // Mi
    case 'F' -> new PianoKey("F", 65);   // Fá
    case 'T' -> new PianoKey("F#", 66);  // Fá sustenido
    case 'G' -> new PianoKey("G", 67);   // Sol
    case 'Y' -> new PianoKey("G#", 68);  // Sol sustenido
    case 'H' -> new PianoKey("A", 69);   // Lá
    case 'U' -> new PianoKey("A#", 70);  // Lá sustenido
    case 'J' -> new PianoKey("B", 71);   // Si
    default -> null;
};
                
                if (pianoKey != null) {
                    piano.play(pianoKey);
                }
            }

            terminal.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}