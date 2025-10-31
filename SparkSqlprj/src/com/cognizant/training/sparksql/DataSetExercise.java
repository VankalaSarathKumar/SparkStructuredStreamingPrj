package com.cognizant.training.sparksql;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.SaveMode;

public class DataSetExercise {
public static void main(String[] args) {
        SparkSession spark=SparkSession.builder().appName("data-set-test-app")
                                                .master("local[*]").getOrCreate();
        spark.sparkContext().setLogLevel("WARN");
        Dataset<Row> dataset1=spark.read().option("header",true).option("inferSchema",true)
                        .csv("c:/test/employee.csv");
        dataset1.where("designation='Developer'").select("id","name").write()
        .mode(SaveMode.Append).json("c:/developers-out-2");
        dataset1.where("designation='Accountant'").select("id","name").write()
        .mode(SaveMode.Append).option("header",true).csv("c:/accountant-out-2");
        dataset1.where("designation='Architect'").select("id","name").write()
        .mode(SaveMode.Append).format("avro").save("c:/architect-out-2");
        dataset1.where("designation='IT-Admin'").select("id","name").write()
        .mode(SaveMode.Append).save("c:/itadmin-out-2");
        dataset1.where("id<1006").write().mode(SaveMode.Overwrite)
                .json("c:/seniors");
        
}
}

