package tp1_dar2025;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class Server {

	public static void main(String[] args) {
		
	   try
	   {
		   ServerSocket socketserver=new ServerSocket(1234);
		   
	   }
	   catch(IOException e)
	   {
		  // TODO Auto-generated catch block 
		   e.printStackTrace();
	   }
	   System.out.println("je suis un serveur en attente la connexion d'un client");
	   try {
		   Socket socket =new Socket("localhost",1234);
		   
	   }
	   catch(UnknownHostException e) {
		   // TODO Auto-generated catch block 
		   e.printStackTrace();
		   
	   }
	   catch(IOException e)
	   {
		   // TODO Auto-generated catch block 
		   e.printStackTrace ();
		   
	   }
System.out.println("un client est connect");
	}

}
