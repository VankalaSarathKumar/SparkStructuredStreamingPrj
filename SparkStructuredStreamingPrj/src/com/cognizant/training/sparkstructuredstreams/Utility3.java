package com.cognizant.training.sparkstructuredstreams;

import org.apache.spark.sql.types.DataTypes;
import org.apache.spark.sql.types.StructField;
import org.apache.spark.sql.types.StructType;

public class Utility3 {
        
	public static StructType custSchema() {
        StructField custIdField = DataTypes.createStructField("custId", DataTypes.IntegerType, false);
        StructField custNameField = DataTypes.createStructField("custName", DataTypes.StringType, false);
        StructField emailField = DataTypes.createStructField("email", DataTypes.StringType, false);
        StructType custSchema=new StructType(new StructField[] {custIdField,custNameField,emailField});
        return custSchema;
}
}