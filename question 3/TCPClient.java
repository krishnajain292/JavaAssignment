import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        String krishnaMessage = "Hello from Krishna Jain";

        try (Socket clientSocket = new Socket("localhost", 6789)) {
            DataOutputStream outToServer = new DataOutputStream(clientSocket.getOutputStream());
            BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            outToServer.writeBytes(krishnaMessage + "\n");

            String modifiedSentence = inFromServer.readLine();
            System.out.println("From Server: " + modifiedSentence);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
