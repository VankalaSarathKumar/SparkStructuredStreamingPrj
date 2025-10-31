package com.cognizant.training.sparkcore;
import java.util.Arrays;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

import scala.Tuple2;

public class PairRddTest4 {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                conf.setMaster("local[*]");
                conf.setAppName("pair-rdd-test-app");
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                JavaRDD<String> rdd1=sc.textFile("c:/test/orders.txt");
                rdd1.map(line->line.split(" ")).mapToPair(arr->new Tuple2<String,String>(arr[0],arr[1]))
                                        .flatMapValues(v->Arrays.asList(v.split(":")).iterator()).collect()
                                        .forEach(System.out::println);
        }

}

