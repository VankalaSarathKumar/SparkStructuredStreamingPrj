package com.cognizant.training.sparkcore;

import java.util.Arrays;
import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

import scala.Tuple2;

public class WordCountClusterTest {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                //conf.setMaster("local[*]");
                conf.setAppName("pair-rdd-test-app");
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                JavaRDD<String> rdd1=sc.textFile("c:/test/words.txt");
                rdd1.flatMap(line->Arrays.asList(line.split(" ")).iterator())
                                        .mapToPair(word->new Tuple2<String,Integer>(word, 1))
                                        .reduceByKey((x,y)->x+y)
                                        .mapToPair(t->new Tuple2<Integer,String>(t._2,t._1))
                                        .sortByKey(false)
                                        .mapToPair(t->new Tuple2<String,Integer>(t._2,t._1))
                                        .collect()
                                        .forEach(System.out::println);
                
                try {
                        Thread.sleep(10*60*1000);
                } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                }
        }

}

