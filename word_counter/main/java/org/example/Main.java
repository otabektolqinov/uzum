package org.example;

import java.util.HashMap;

public class Main {
    public static String wordCounter(String input, int n){
        if (input.isEmpty())
            return "Input is invalid. It cannot be empty";

        String[] s = input.toLowerCase().split(" ");
        HashMap<String, Integer> words = new HashMap<>();
        for (String word: s){
            if (words.containsKey(word)){
                int oldNum = words.get(word);
                words.replace(word, oldNum, oldNum + 1);
            } else {
                words.put(word, 1);
            }

            if (words.get(word) == n){
                return word;
            }
        }
        return null;

    }

    public static void main(String[] args) {
        System.out.println(wordCounter("hello world hello world", 1));
    }
}