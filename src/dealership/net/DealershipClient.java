package dealership.net;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class DealershipClient {

    public static void main(String args[]) throws Exception {
        try(Socket socket = new Socket("localhost",5555);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            BufferedReader kb = new BufferedReader(new InputStreamReader(System.in))){

            System.out.println("Connected. Type PING or exit.");

            while (true){
                String msg = kb.readLine();
                if (msg == null || msg.equalsIgnoreCase("exit")) break;

                out.println(msg);
                String response = in.readLine();
                System.out.println("SERVER: "+ response);
            }
        }
    }
}
