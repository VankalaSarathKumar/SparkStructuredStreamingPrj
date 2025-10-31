package com.cognizant.training.sparkcore;

import java.util.Arrays;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

import scala.Tuple2;

public class ReduceTest {
        public static void main(String[] args) {
                SparkConf conf=new SparkConf();
                //spark uses local cluster with as many nodes
                //as the number of core cpus
                conf.setMaster("local[*]");
                conf.setAppName("pair-rdd-test-app");
                
                JavaSparkContext sc=new JavaSparkContext(conf);
                sc.setLogLevel("WARN");
                JavaRDD<Integer> rdd1=sc.parallelize(Arrays.asList(5,2,10,13,19,6));
                int sum=rdd1.filter(x->x%2==0).map(x->x*x)
                                        .reduce((x,y)->x+y);
                System.out.println("sum:"+sum);
        }

}

