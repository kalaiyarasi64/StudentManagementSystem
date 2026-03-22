package services;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.Scanner;

/**
 * Student Service with MongoDB integration
 * Author: Kalaiyarasi T
 */
public class StudentServiceDB {

    private MongoCollection<Document> collection;
    private Scanner scanner;

    // Constructor
    public StudentServiceDB() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        if(db != null) {
            System.out.println("🎉 MongoDB Connected successfully!");
        } else {
            System.out.println("❌ MongoDB connection failed!");
            System.exit(0); // Stop app if DB not connected
        }

        // Get students collection (will create if doesn't exist)
        collection = db.getCollection("students");
        scanner = new Scanner(System.in);
    }

    // Add a new student
    public void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        // Check if student with same ID exists
        Document existing = collection.find(new Document("id", id)).first();
        if(existing != null) {
            System.out.println("❌ Student with this ID already exists!");
            return;
        }

        Document student = new Document("id", id)
                                .append("name", name)
                                .append("marks", new Document()); // Empty marks initially

        collection.insertOne(student); // Programmatically store in MongoDB
        System.out.println("✅ Student added to DB!");
    }

    // Add / update marks for a student
    public void addMarks() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        Document student = collection.find(new Document("id", id)).first();
        if(student == null) {
            System.out.println("❌ Student not found!");
            return;
        }

        System.out.print("Enter Subject Name: ");
        String subject = scanner.nextLine();
        System.out.print("Enter Marks: ");
        int mark;
        try {
            mark = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid marks entered!");
            return;
        }

        Document marks = (Document) student.get("marks");
        marks.put(subject, mark);

        collection.updateOne(
            new Document("id", id),
            new Document("$set", new Document("marks", marks))
        );

        System.out.println("✅ Marks updated in DB!");
    }

    // View all students
    public void viewStudents() {
        System.out.println("\n--- All Students ---");
        for(Document doc : collection.find()) {
            System.out.println("ID: " + doc.getString("id") +
                               ", Name: " + doc.getString("name"));
            System.out.println("Marks: " + doc.get("marks"));
            System.out.println("------------------------");
        }
    }

    // Delete a student
    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();

        Document student = collection.find(new Document("id", id)).first();
        if(student == null) {
            System.out.println("❌ Student not found!");
            return;
        }

        collection.deleteOne(new Document("id", id));
        System.out.println("✅ Student deleted from DB!");
    }

    // Get scanner for MainDB input
    public Scanner getScanner() {
        return scanner;
    }
}