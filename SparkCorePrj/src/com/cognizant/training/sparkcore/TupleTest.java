package com.cognizant.training.sparkcore;

import scala.Tuple3;

public class TupleTest {
public static void main(String[] args) {
        Tuple3<Integer, String,Double> t=new Tuple3<>(32,"Rajiv", 23.45);
        System.out.println(t._1());
        System.out.println(t._2());
        System.out.println(t._3());
        
}
}