package remotepc_v2.Client;

import java.awt.Graphics;
import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ReceiveScreenServer extends Thread{

    private ObjectInputStream cObjectInputStream = null;
    private JPanel panel = null;
    private boolean continueLoop = true;
    InputStream inputStream = null;
    Image image = null;

    public ReceiveScreenServer(InputStream in,JPanel p){
        inputStream = in;
        panel = p;
        start();
    }

    public void run(){
        try {
            while(continueLoop){
                byte[] bytes = new byte[1024*1024];
                int count = 0;
                
                do {
                    count += inputStream.read(bytes, count, bytes.length-count);
                }while(!(count > 4 && bytes[count-2] == (byte)-1 && bytes[count-1] == (byte)-39));
                
                image = ImageIO.read(new ByteArrayInputStream(bytes));
                image = image.getScaledInstance(panel.getWidth(), panel.getHeight(), Image.SCALE_FAST);

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        Graphics gp = panel.getGraphics();
                        gp.drawImage(image, 0, 0, panel.getWidth(), panel.getHeight(), panel);
                    }
                });
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
 
    
//    private ObjectInputStream cObjectInputStream;
//    private JPanel cPanel;
//    private boolean continueLoop = true;
//
//    public ReceiveScreenServer(InputStream in, JPanel p){
//        try {
//            cObjectInputStream = new ObjectInputStream(in);
//        } catch (IOException ex) {
//            ex.printStackTrace();
//        }
//        
//        cPanel = p;
//        start();
//    }
//
//    public void run(){
//        try {
//            while (continueLoop) {
//                byte[] bytes = readImageData();
//                Image image = ImageIO.read(new ByteArrayInputStream(bytes));
//                image = image.getScaledInstance(cPanel.getWidth(), cPanel.getHeight(), Image.SCALE_FAST);
//
//                Graphics graphics = cPanel.getGraphics();
//                graphics.drawImage(image, 0, 0, cPanel.getWidth(), cPanel.getHeight(), cPanel);
//            }
//        } catch (IOException ex) {
//            ex.printStackTrace();
//        }
//    }
//
//    private byte[] readImageData() throws IOException {
//        int size = cObjectInputStream.readInt();
//        byte[] bytes = new byte[size];
//        
//        int offset = 0;
//        int bytesRead;
//        
//        while (offset < size && (bytesRead = cObjectInputStream.read(bytes, offset, size - offset)) != -1) {
//            offset += bytesRead;
//        }
//        
//        return bytes;
//    }
}
