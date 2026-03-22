package services; // optional, remove if not using packages

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnection {

    // Change connection string if using local or Atlas
    // Local MongoDB Compass
    // private static final String CONNECTION_STRING = "mongodb://localhost:27017";

    // MongoDB Atlas Example:
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";


    // Database name
    private static final String DATABASE_NAME = "studentDB";

    // Method to get database connection
    public static MongoDatabase getDatabase() {
        // Create MongoDB client
        MongoClient client = MongoClients.create(CONNECTION_STRING);

        // Return database
        return client.getDatabase(DATABASE_NAME);
    }
}