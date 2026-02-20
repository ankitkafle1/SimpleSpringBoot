package com.ankit.de.p.core;

import com.couchbase.client.core.error.CouchbaseException;
import com.couchbase.client.java.Bucket;
import com.couchbase.client.java.Cluster;
import com.couchbase.client.java.ClusterOptions;
import com.couchbase.client.java.Collection;
import com.couchbase.client.java.json.JsonObject;
import com.couchbase.client.java.kv.GetResult;

import java.time.Duration;
import java.util.UUID;

public class Config {
    // Update these variables to point to your Couchbase Server instance and credentials.

    public static void main(String[] args) {
         String connectionString = "couchbase://192.168.1.66";
         String username = "";
         String password = "";
         String bucketName = "test_db";

// Alternatively, connect without customizing the cluster envionrment.
        Cluster cluster = Cluster.connect(connectionString, username, password);

        Bucket bucket = cluster.bucket(bucketName);
        Collection collection = bucket.defaultCollection();
        JsonObject json = JsonObject.create().put("status", "awesome");
        String docId = UUID.randomUUID().toString();
        try {
            collection.upsert(docId, json);
        } catch (CouchbaseException e) {
            System.err.println("Error: " + e.getMessage());
        }
// Get a document
        try {
            GetResult result = collection.get(docId);
            JsonObject content = result.contentAsObject();
            String status = content.getString("status");
            System.out.println("Couchbase is " + status);
        } catch (Exception e) {
            System.err.println("Error getting document: " + e.getMessage());
        }
    }
}
