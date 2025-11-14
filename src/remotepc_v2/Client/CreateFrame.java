package remotepc_v2.Client;

import java.awt.BorderLayout;
import java.beans.PropertyVetoException;
import java.io.InputStream;
import java.net.Socket;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import java.io.IOException;


public class CreateFrame extends Thread{
    String width="", height="";
    private Socket cSocket = null;
    //private JFrame frame = new JFrame();
    private JDesktopPane desktop;
    private JInternalFrame interFrame;
    private JPanel cPanel;

    public CreateFrame(Socket cSocket, String width, String height) {
        this.width = width;
        this.height = height;
        this.cSocket = cSocket;
        desktop = new JDesktopPane();
        interFrame = new JInternalFrame("Server Screen", true, true, true);
        cPanel = new JPanel();
        start();
    }

    public void drawGUI() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);		
        
        interFrame.setLayout(new BorderLayout());
        interFrame.getContentPane().add(cPanel, BorderLayout.CENTER);
        interFrame.setSize(100,100);
        desktop.add(interFrame);

        try {
            interFrame.setMaximum(true);
        } catch(PropertyVetoException ex) { 
            ex.printStackTrace();
        }
       
        frame.add(desktop, BorderLayout.CENTER);
        interFrame.setVisible(true);
        frame.setVisible(true);
        cPanel.setFocusable(true);
    }

    public void run() { 
        drawGUI();
        try{
            InputStream in = cSocket.getInputStream();
            new ReceiveScreenServer(in,cPanel);
            new SendEventsToServer(cSocket,cPanel,width,height);
        }catch (IOException ex){
            ex.printStackTrace();
        }
        
    }
}
