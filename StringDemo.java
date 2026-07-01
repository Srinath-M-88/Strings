package com.java.Strings;

public class StringDemo {
    
    public void stringcomparision(String str1, String str2){
        if(str1.equals(str2)){
            System.out.println("Both are equal");
        }
        else{
            System.out.println("Both are not equal");
        }
    }
    public static void main(String[] args) {
        StringDemo s=new StringDemo();

        // String str1="Codegnan";
        // String str2= new String("Codegnan");
        // String str3=str2.intern();
        // s.stringcomparision(str1, str2);
        char []str={65,66,67,68,69};
        byte []b1={65,66,67,68,69};
        String str1=new String(str);
        String str2= new String(b1);
        System.out.println(str1);
        System.out.println(str2);
        System.out.println(str1.equals(str2));
        // System.out.println(str2.getBytes());
        // System.out.println(str1.toCharArray());
        String str4="Codegnan";
        byte []b2=str2.getBytes();
        char []str3=str1.toCharArray();
        System.out.println(b2);
        System.out.println(str3);
        System.out.println(str1.charAt(0));
        System.out.println(str4.indexOf('g'));
        System.out.println(str1.lastIndexOf('n'));
        System.out.println(str4.codePointAt(0));
        
        String str5= String.valueOf(str);
        System.out.println(str5);

        String str6= "codegnan it solutions pvt ltd";
        //char[] str6Array = str6.toCharArray();
        String s1 = "";

        for(int i=str6.length()-1;i>=0;i--){
            s1+=str6.charAt(i);

        }
        System.out.println(s1);
    }
}
