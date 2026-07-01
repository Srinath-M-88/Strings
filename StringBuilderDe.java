package com.java.Strings;

public class StringBuilderDe {
    public static void main(String[] args) {
        String str="Srinath";
        StringBuilder sb= new StringBuilder("");
        sb.toString();
        char ch= Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        sb.append(str);
        sb.append(" Molangiri");
        System.out.println(sb);

    }
    
}
