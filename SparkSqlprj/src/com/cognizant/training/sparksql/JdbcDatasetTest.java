package com.cognizant.training.sparksql;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

public class JdbcDatasetTest {
public static void main(String[] args) {
        SparkSession spark=SparkSession.builder().appName("jdbc-data-set-test-app")
                                                .master("local[*]").getOrCreate();
        spark.sparkContext().setLogLevel("WARN");
        Dataset<Row> dataset1=spark.read().format("jdbc").
                        option("url","jdbc:mysql://localhost:3306/trainingdb").
                        option("dbtable","customer").option("user","root").
                        option("password","Password@1").load();
        dataset1.show();
}
}



