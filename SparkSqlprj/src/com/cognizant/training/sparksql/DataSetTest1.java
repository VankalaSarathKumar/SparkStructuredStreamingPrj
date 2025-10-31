package com.cognizant.training.sparksql;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class DataSetTest1 {
public static void main(String[] args) {
        SparkSession spark=SparkSession.builder().appName("data-set-test-app")
                                                .master("local[*]").getOrCreate();
        spark.sparkContext().setLogLevel("WARN");
        Dataset<Row> dataset1=spark.read().json("c:/test/users.json");
        dataset1.show();
}
}
