package fr.nexus.erp;

import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import static org.apache.spark.sql.functions.col;

public class DataEngine {

    public static void runPipeline() {

        System.setProperty("hadoop.home.dir", "C:\\hadoop");

        SparkSession spark = SparkSession.builder()
                .appName("NexusETL")
                .master("local[*]")
                .getOrCreate();

        Dataset<Row> df = spark.read()
                .format("jdbc")
                .option("url", "jdbc:mysql://localhost:3306/nexus_erp")
                .option("dbtable", "serveurs")
                .option("user", "root")
                .option("password", "")
                .load();

        Dataset<Row> processedDf = df.select("nom_serveur", "region", "statut")
                .filter(col("region").isNotNull())
                .orderBy(col("region").asc(), col("nom_serveur").asc());

        processedDf.write()
                .mode("overwrite")
                .partitionBy("region")
                .json("archives_logs_serveurs");

        spark.stop();
    }
}