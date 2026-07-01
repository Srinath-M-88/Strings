package com.java.Strings;

public class StrBuff {
    public static void main(String[] args) {
        StringBuffer str1= new StringBuffer("Education");
        StringBuffer str2= new StringBuffer("education");
        System.out.println(str2.compareTo(str1));
        System.out.println(str1.capacity());
        System.out.println(str1.length());
        str1.append("   ComputersComputettuuy   ");
        System.out.println(str1.capacity());
        System.out.println(str1.length());
        str1.trimToSize();
        System.out.println("after trimming"+str1.capacity());
        System.out.println("after trimming"+str1.length());
        str1.setLength(18);
        System.out.println(str1);
        System.out.println(str1.substring(4,9));
    }
    
}
