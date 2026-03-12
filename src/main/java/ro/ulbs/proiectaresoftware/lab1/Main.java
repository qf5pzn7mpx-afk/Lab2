package ro.ulbs.proiectaresoftware.lab1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String alfabet = "";
        for (char c = 'a'; c <= 'z'; c++) {
            alfabet += c;
        }
        System.out.println("Litere mici: " + alfabet.toLowerCase());
        System.out.println("Majuscule:   " + alfabet.toUpperCase());
        System.out.println("---");
        String[] segmente = splitByVowels(alfabet);

        System.out.println("Segmentele rezultate:");
        for (int i = 0; i < segmente.length; i++) {
            System.out.println("array[" + i + "] = \"" + segmente[i] + "\";");
        }
    }
        private static String[] splitByVowels (String text){
            List<String> rezultate = new ArrayList<>();
            String vocale = "aeiou";
            int i = 0;
            while (i < text.length()) {
                if (vocale.indexOf(text.charAt(i)) != -1) {
                    StringBuilder segment = new StringBuilder();
                    segment.append(text.charAt(i));
                    int j = i + 1;
                    while (j < text.length() && vocale.indexOf(text.charAt(j)) == -1) {
                        segment.append(text.charAt(j));
                        j++;
                    }
                    rezultate.add(segment.toString());
                    i = j;
                } else {
                    i++;
                }
            }
            return rezultate.toArray(new String[0]);
        }
    }
