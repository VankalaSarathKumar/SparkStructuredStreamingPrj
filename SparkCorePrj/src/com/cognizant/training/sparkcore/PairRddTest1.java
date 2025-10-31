package com.cognizant.training.sparkcore;

import java.util.Arrays;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

import scala.Tuple2;

public class PairRddTest1 {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                conf.setMaster("local[*]");
                conf.setAppName("pair-rdd-test-app");
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                List<Tuple2<String, Integer>> list=Arrays.asList(new Tuple2<>("a", 5),
                                new Tuple2<>("b", 6),
                                new Tuple2<>("b", 8),
                                new Tuple2<>("a", 12),
                                new Tuple2<>("b", 3),
                                new Tuple2<>("a", 4),
                                new Tuple2<>("c", 6),
                                new Tuple2<>("c",2));
                JavaPairRDD<String, Integer> pairRdd1=sc.parallelizePairs(list);
                JavaPairRDD<String, Iterable<Integer>> pairRdd2=pairRdd1.groupByKey();
                 pairRdd2.collect().forEach(t->{
                         System.out.println("values for key:"+t._1);
                         t._2.forEach(System.out::println);
                 });
        }

}
