package remotepc_v2.Server;

import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.GraphicsDevice;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Connection {
    ServerSocket socket = null;
    DataInputStream password = null;
    DataOutputStream verify = null;
    String width = "";
    String height = "";

    public Connection(int port,String passServer){
        Robot robot = null;
        Rectangle rectangle = null;
        try{
            socket=new ServerSocket(port);

            GraphicsEnvironment gEnv = GraphicsEnvironment.getLocalGraphicsEnvironment();
            GraphicsDevice gDev = gEnv.getDefaultScreenDevice();

            Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
            width = ""+dim.getWidth();
            height = ""+dim.getHeight();
            rectangle = new Rectangle(dim);
            robot = new Robot(gDev);

            while(true){
                Socket sc = socket.accept();
                password = new DataInputStream(sc.getInputStream());
                verify = new DataOutputStream(sc.getOutputStream());
                String pssword = password.readUTF();

                if(pssword.equals(passServer)){
                    verify.writeUTF("valid");
                    verify.writeUTF(width);
                    verify.writeUTF(height);
                    new SendScreenToClient(sc,robot,rectangle);
                    new ReceiveEventsClient(sc,robot);
                }
                else{
                    verify.writeUTF("invalid");
                }
            }
        }catch (Exception ex){
                ex.printStackTrace();
        }
    }
    
}
