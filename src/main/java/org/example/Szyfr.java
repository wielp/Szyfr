package org.example;

public class Szyfr {
    private String text;
    private int key;

    public Szyfr() {
    }

    public Szyfr(String text, int key) {
        this.text = text;
        this.key = key;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public String encrypt() {
        StringBuilder result = new StringBuilder();
        int shift = key % 26;

        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                char shifted = (char) ('a' + (c - 'a' + shift + 26) % 26);
                result.append(shifted);
            } else if (c == ' ') {
                result.append(c);
            }
        }
        return result.toString();
    }

    public String getText() {
        return text;
    }

    public int getKey() {
        return key;
    }
}
