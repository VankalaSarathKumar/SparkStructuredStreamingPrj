package com.cognizant.training.sparksql;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.types.DataTypes;
import org.apache.spark.sql.types.StructField;
import org.apache.spark.sql.types.StructType;

public class UserDefinedSchemaTest {
        public static void main(String[] args) {
                SparkSession spark = SparkSession.builder().appName("user-defined-schema-test-app").master("local[*]")
                                .getOrCreate();
                spark.sparkContext().setLogLevel("WARN");
                StructField idField = DataTypes.createStructField("emp_id", DataTypes.IntegerType, false);
                StructField nameField = DataTypes.createStructField("emp_name", DataTypes.StringType, false);
                StructField designationField = DataTypes.createStructField("designation", DataTypes.StringType, false);
                StructType empSchema=new StructType(new StructField[] {idField,nameField,designationField});
                Dataset<Row> ds=spark.read().option("header", true).schema(empSchema).csv("c:/test/employee.csv");
                
                ds.show();
        }
}

