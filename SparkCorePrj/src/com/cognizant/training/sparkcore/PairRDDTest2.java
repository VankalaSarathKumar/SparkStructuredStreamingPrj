package com.cognizant.training.sparkcore;

import java.util.Arrays;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

import scala.Tuple2;

public class PairRDDTest2 {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                conf.setMaster("local[*]");
                conf.setAppName("pair-rdd-test-app");
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                JavaRDD<String> rdd1=sc.textFile("c:/test/userdata.tsv");
                /*JavaRDD<String[]> rdd2=rdd1.map(line->line.split("\t"));
                JavaPairRDD<String, String> rdd3=rdd2.mapToPair(arr->new Tuple2<String,String>(arr[0], arr[1]));
                rdd3.collect().forEach(System.out::println);
                */
                rdd1.map(line->line.split("\t"))
                .mapToPair(arr->new Tuple2<String,String>(arr[0], arr[1])).collect().forEach(System.out::println);
        }

}

