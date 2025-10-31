package com.cognizant.training.sparkcore;

import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

public class RDDTransformationTest1 {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                conf.setMaster("local[*]");
                conf.setAppName("rdd-transformation-app");
               
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                JavaRDD<String> rdd1=sc.textFile("c:/test/*.txt");
                
                List<String> list= rdd1.filter(x->x.startsWith("s")).map(x->x.toUpperCase()).collect();
                list.forEach(s->System.out.println(s));
        }

}
