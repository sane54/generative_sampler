package generative_sampler;


import java.io.File;
import java.util.Random;
import org.jfugue.*;
import javax.sound.midi.Sequencer;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Soundbank;
import javax.sound.midi.Synthesizer;



public class guitarSamplerAABA {
     
    static class guitarPerm implements Runnable {

        private Thread tperm;
        static int length;
        static int tempo;
        static String form;

        
        
        public guitarPerm(int l, int t, String f){
            length = l;
            tempo = t;
            form = f;
        }

        public void start (){
           System.out.println("Starting permutations " );
           if (tperm == null) {
              tperm = new Thread (this);
              tperm.start ();
           }
        }

        public void run() {
            // initialize permutation
            System.out.println("I'm running " );
            
            int side_limit = 120;
            int[] a  = new int[side_limit];
            byte Rbyte;
            int indec;
            Random generator = new Random();
            int pbars = 4;
            int bars = 20 + 10 * generator.nextInt(6);
            bars = 20;
            for (int i = 0; i < side_limit; i++)
                a[i] = i;
            byte voices_limit;
            //Byte voice_counter = 0;
            while (true) {
                voices_limit = (byte)(1);
                System.out.println("voice_limit: " + voices_limit);
                int duration_limit = generator.nextInt(7) + 1; //6
                System.out.println("duration_limit: " + duration_limit);
                float duration_divisor = 2*(generator.nextInt(16) + 1);
                System.out.println("duration_divisor: " + duration_divisor);
                float duration_unit = 1/duration_divisor;
                //duration_unit = (float) 0.0625;
                System.out.println("duration_unit: " + duration_unit);
//                for (int i = 0; i < side_limit; i++) {
//                    System.out.print(a[i] + ", ");
//                }
//                System.out.println();
                Pattern apattern = new Pattern();
                Pattern bpattern = new Pattern();
                Pattern cpattern = new Pattern();
                Pattern dpattern = new Pattern();
                Pattern jpattern = new Pattern();
                Pattern coda = new Pattern();
                apattern.addElement(new Tempo(120*(generator.nextInt(6)+1)));
                for (byte voice_counter = 0; voice_counter < voices_limit; voice_counter++) {
                    apattern.addElement(new Voice(voice_counter));
                    byte instbyte = (byte)0;
                    //if (voice_counter == 0) instbyte = 1 ;
                    //if (generator.nextInt(2) == 0) instbyte = 1;

                    Note Rnote;

                    //offset = (generator.nextInt( 4 ))*12;
                    for (int i = 1; i < bars; i++) {

                        //instbyte = 9;
                        apattern.addElement(new Instrument(instbyte));
                        indec = a[generator.nextInt(side_limit)];
                        //DEBUG
                        //System.out.println (indec);
                        Rbyte = (byte)indec;
                        //Rnote = new Note(Rbyte, 3.00);
                        Rnote = new Note(Rbyte, ((float)generator.nextInt(duration_limit) + 1)*duration_unit);
                        apattern.addElement(Rnote);
                        //DEBUG
                        //System.out.println (jpattern.getMusicString());
                    }//end for
                    for (int i = 1; i < bars; i++) {

                        //instbyte = 9;
                        bpattern.addElement(new Instrument(instbyte));
                        indec = a[generator.nextInt(side_limit)];
                        //DEBUG
                        //System.out.println (indec);
                        Rbyte = (byte)indec;
                        //Rnote = new Note(Rbyte, 3.00);
                        Rnote = new Note(Rbyte, ((float)generator.nextInt(duration_limit) + 1)*duration_unit);
                        bpattern.addElement(Rnote);
                        //DEBUG
                        //System.out.println (jpattern.getMusicString());
                    }//end for
                    for (int i = 1; i < bars; i++) {

                        //instbyte = 9;
                        bpattern.addElement(new Instrument(instbyte));
                        indec = a[generator.nextInt(side_limit)];
                        //DEBUG
                        //System.out.println (indec);
                        Rbyte = (byte)indec;
                        //Rnote = new Note(Rbyte, 3.00);
                        Rnote = new Note(Rbyte, ((float)generator.nextInt(duration_limit) + 1)*duration_unit);
                        cpattern.addElement(Rnote);
                        //DEBUG
                        //System.out.println (jpattern.getMusicString());
                    }//end for
                    for (int i = 1; i < bars; i++) {

                        //instbyte = 9;
                        bpattern.addElement(new Instrument(instbyte));
                        indec = a[generator.nextInt(side_limit)];
                        //DEBUG
                        //System.out.println (indec);
                        Rbyte = (byte)indec;
                        //Rnote = new Note(Rbyte, 3.00);
                        Rnote = new Note(Rbyte, ((float)generator.nextInt(duration_limit) + 1)*duration_unit);
                        dpattern.addElement(Rnote);
                        //DEBUG
                        //System.out.println (jpattern.getMusicString());
                    }//end for
                    for (int i = 1; i < bars; i++) {

                        //instbyte = 9;
                        coda.addElement(new Instrument(instbyte));
                        indec = a[generator.nextInt(side_limit)];
                        //DEBUG
                        //System.out.println (indec);
                        Rbyte = (byte)indec;
                        //Rnote = new Note(Rbyte, 3.00);
                        Rnote = new Note(Rbyte, ((float)generator.nextInt(duration_limit) + 1)*duration_unit);
                        coda.addElement(Rnote);
                        //DEBUG
                        //System.out.println (jpattern.getMusicString());
                    }//end for
                    //jpattern.add("Rwwwwwwww");
                    jpattern.add(apattern);
                    jpattern.add(apattern);
                    jpattern.add(bpattern);
                    jpattern.add(apattern);
                    jpattern.add(cpattern);
                    jpattern.add(cpattern);
                    jpattern.add(dpattern);
                    jpattern.add(cpattern);
                    jpattern.add(apattern);
                    jpattern.add(apattern);
                    jpattern.add(bpattern);
                    jpattern.add(apattern);
                    jpattern.add(coda);
                }

            
            System.out.println(jpattern.getMusicString());
//            jpattern.add(jpattern);
//            jpattern.add(jpattern);
            Synthesizer synth;
            Player player;
            Soundbank soundbank;
            String dir_string = "/home/pi/Desktop/soundfonts/";
            if (System.getProperty("os.name").contains("Windows")) {
            dir_string = 
                "C:\\Users\\witzg\\OneDrive\\Documents\\Soundfonts\\guitarsoundfont\\";
            }
            File sf_dir = new File(dir_string);
            String[] sflist= sf_dir.list();
            try {
                System.out.println("Getting Synth");
                synth = MidiSystem.getSynthesizer();
                System.out.println("Opening Synth");
                synth.open();
                soundbank = synth.getDefaultSoundbank();
                Integer file_index = generator.nextInt(sflist.length);
                String file_path = dir_string + sflist[file_index];
                System.out.println(file_path);
                File sbfile = new File(file_path);
                synth.unloadAllInstruments(soundbank);
                soundbank = MidiSystem.getSoundbank(sbfile);
                Boolean did_it_load = synth.loadAllInstruments(soundbank);
                System.out.println("did it load: " + did_it_load);
                Sequencer myseq = Player.getSequencerConnectedToSynthesizer(synth);
                System.out.println(myseq.getDeviceInfo());
                player = new Player(myseq);
            }
            catch (Exception e) {
                System.out.println(e);
                System.out.println("I could not initialize Synth");
                return;
            }
                player.play(jpattern);
                player.close();
            } //end while
        }//end method Run
    }//end class Perm
}//end PermutationsLex_thread_queue2.java




