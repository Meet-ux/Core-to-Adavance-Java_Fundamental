import java.io.*;

public class tut111 {
    public static void main(String[] args) {
        File myFile = new File("example.txt");

        try {
            // 1. Create file
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }

            // 2. Write into file (overwrite mode)
            FileWriter writer = new FileWriter("example.txt");
            writer.write("Hello, this is File Handling in Java.\n");
            writer.write("This is line 2.\n");
            writer.close();
            System.out.println("Successfully wrote to the file.");

            // 3. Append into file
            FileWriter writerAppend = new FileWriter("example.txt", true);
            writerAppend.write("This line is appended.\n");
            writerAppend.close();
            System.out.println("Successfully appended to the file.");

            // 4A. Read file (character by character)
            FileReader reader = new FileReader("example.txt");
            int ch;
            System.out.println("\nReading character by character:");
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
            reader.close();

            // 4B. Read file (line by line using BufferedReader)
            BufferedReader br = new BufferedReader(new FileReader("example.txt"));
            String line;
            System.out.println("\nReading line by line:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

            // 5. Get file info
            System.out.println("\nFile Information:");
            System.out.println("File name: " + myFile.getName());
            System.out.println("Absolute path: " + myFile.getAbsolutePath());
            System.out.println("Writable: " + myFile.canWrite());
            System.out.println("Readable: " + myFile.canRead());
            System.out.println("File size: " + myFile.length() + " bytes");

            // 6. Delete file
            if (myFile.delete()) {
                System.out.println("\nDeleted the file: " + myFile.getName());
            } else {
                System.out.println("\nFailed to delete the file.");
            }

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
