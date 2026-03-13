package ro.ulbs.proiectaresoftware.lab2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> x = new ArrayList<>();
        List<Integer> y = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < 5; i++) x.add(rand.nextInt(11));
        for (int i = 0; i < 7; i++) y.add(rand.nextInt(11));

        Collections.sort(x);
        Collections.sort(y);

        System.out.println("Lista x: " + x);
        System.out.println("Lista y: " + y);

        List<Integer> xPlusY = new ArrayList<>(x);
        xPlusY.addAll(y);
        Collections.sort(xPlusY);
        System.out.println("a) xPlusY (toate elementele): " + xPlusY);

        Set<Integer> zSet = new TreeSet<>(x);
        zSet.retainAll(y);
        System.out.println("b) zSet (valori comune): " + zSet);

        List<Integer> xMinusY = new ArrayList<>(x);
        xMinusY.removeAll(y);
        System.out.println("c) xMinusY (x fără y): " + xMinusY);

        int p = 4;
        Set<Integer> xPlusYLimitedByP = new TreeSet<>();

        for (Integer val : x) {
            if (val <= p) xPlusYLimitedByP.add(val);
        }
        for (Integer val : y) {
            if (val <= p) xPlusYLimitedByP.add(val);
        }
        System.out.println("d) xPlusYLimitedByP (<= " + p + "): " + xPlusYLimitedByP);
    }
}

