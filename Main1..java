//first quetion

/*import java.lang.String;
import java.lang.System;
public class Main{
    public static void main(String[]args){
        int a=10,b=20;
        System.out.println(a+" "+b);
        m1();
        m2();
    }
    static void m1(){
        int a=30,b=40;
        System.out.println(a+" "+b);
    }
    static void m2(){
        int a=50,b=60;
        System.out.print(a+" "+b);
    }
}

//second quetoin

import java.lang.String;
import java.lang.System;

class A{
    static void m1(){
        System.out.println("class A executed sucessfully");
    }
}

public class Main{
    public static void main(String[]args){
        System.out.println("Main class executed sucessfully");
    }
}

class B{
    static void m2(){
        System.out.println("classs B executed sucessfully");
    }
}


/// access of different class in main class 


import java.lang.String;
import java.lang.System;

class A{
    static void m1(){
        System.out.println("class A executed sucessfully");
    }
}

public class Main{
    public static void main(String[]args){
        A obj1 = new A();
        B obj2 = new B();
        obj1.m1();
        System.out.println("Main class executed sucessfully");
        obj2.m2();
    }
}

class B{
    static void m2(){
        System.out.println("classs B executed sucessfully");
    }
}



//third quetion

import java.lang.String;
import java.lang.System;
class A{
    void m1(){
        System.out.println("executed class A");
    }
}

public class Classes{
    public static void main(String[]args){
        System.out.println("Main class executed ");
    }
}

class B {
    void m2(){
        System.out.println("class B executed ");
    }
}
*/
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Scanner;
import java.lang.String;
import java.lang.System;

public class Main{
    public static void main(String[]args) throws Exception{
        DataInputStream ds = new DataInputStream(System.in);
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no. of elements in an array :");
        int a = Integer.parseInt(ds.readLine());
        System.out.print("enter the elements of array:");
        int [] arr1 = new int [a];
        int [] arr2 = new int [a];
        int sum = 1;
        for(int i=0;i<a;i++){
            arr1[i]=Integer.parseInt(ds.readLine());
        }
        for(int i=0;i<a;i++){
            sum=1;
            for(int j=0;j<a;j++){
                if(arr1[i]==arr1[j]){
                    
                }
                else{
                    sum=sum*arr1[j];
                }
            }
            arr2[i]=sum;
        }
        for(int k=0;k<a;k++){
            System.out.print(arr2[k]+",");
        }
    }
}





