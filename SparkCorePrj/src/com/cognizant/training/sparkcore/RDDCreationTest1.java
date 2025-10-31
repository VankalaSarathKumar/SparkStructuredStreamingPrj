package com.cognizant.training.sparkcore;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

public class RDDCreationTest1 {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                conf.setMaster("local[*]");
                conf.setAppName("rdd-creation-app");
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                JavaRDD<String> rdd1=sc.textFile("c:/test/*.txt");
                
                List<String> list= rdd1.collect();
                list.forEach(System.out::println);
        }

}
