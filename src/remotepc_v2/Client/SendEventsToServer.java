package remotepc_v2.Client;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JPanel;

public class SendEventsToServer  implements KeyListener, MouseMotionListener, MouseListener{
    
    private Socket cSocket = null;
    private JPanel panel = null;
    private PrintWriter writer = null;
    String width = "", height = "";
    double w;
    double h;

    SendEventsToServer(Socket s, JPanel p, String width, String height){
        cSocket = s;
        panel = p;
        this.width = width;
        this.height = height;
        w = Double.valueOf(width.trim()).doubleValue();
        h = Double.valueOf(height.trim()).doubleValue();

        panel.addKeyListener(this);
        panel.addMouseListener(this);
        panel.addMouseMotionListener(this);

        try {
            writer = new PrintWriter(cSocket.getOutputStream());
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }


    public void mouseMoved(MouseEvent e){
        double xScale = (double)w/panel.getWidth();
        double yScale = (double)h/panel.getHeight();
        writer.println(Commands.MOVE_MOUSE.getAbbrev());
        writer.println((int)(e.getX()*xScale));
        writer.println((int)(e.getY()*yScale));
        writer.flush();
        //System.out.println("GT xScale= "+ xScale + "GT yScale= "+ yScale + "GT w= "+ w + "GT h= "+ h + "GT panelW="+ panel.getWidth() + "GT panelH = "+panel.getHeight());
    }    

    public void mousePressed(MouseEvent e){
//        writer.println(Commands.PRESS_MOUSE.getAbbrev());
//        int button = e.getButton();
//        int xButton = 16;
//        if(button==3){
//                xButton = 4;
//        }
//        writer.println(xButton);
//        writer.flush();
        sendMouseButtonCommand(Commands.PRESS_MOUSE, e.getButton());
    }
    
    public void mouseDragged(MouseEvent e){
    }
    
    public void mouseClicked(MouseEvent e){
    }

    public void mouseReleased(MouseEvent e){
//        writer.println(Commands.RELEASE_MOUSE.getAbbrev());
//        int button = e.getButton();
//        int xButton = 16;
//        if(button==3){
//                xButton = 4;
//        }
//        writer.println(xButton);
//        writer.flush();
//        System.out.println("giá trị nhấn chuột = "+ e.getButton());
        sendMouseButtonCommand(Commands.RELEASE_MOUSE, e.getButton());
    }

    public void mouseEntered(MouseEvent e){
     }

    public void mouseExited(MouseEvent e){
    }

    public void keyTyped(KeyEvent e){
    }

    public void keyPressed(KeyEvent e){
//        writer.println(Commands.PRESS_KEY.getAbbrev());
//        writer.println(e.getKeyCode());
//        writer.flush();
        sendKeyCommand(Commands.PRESS_KEY, e.getKeyCode());
    }

    public void keyReleased(KeyEvent e){
//        writer.println(Commands.RELEASE_KEY.getAbbrev());
//        writer.println(e.getKeyCode());
//        writer.flush();
        sendKeyCommand(Commands.RELEASE_KEY, e.getKeyCode());
    }
    
    private void sendMouseButtonCommand(Commands command, int button) {
        writer.println(command.getAbbrev());
        int xButton = (button == 3) ? 4 : 16;
        writer.println(xButton);
        writer.flush();
    }

    private void sendKeyCommand(Commands command, int keyCode) {
        writer.println(command.getAbbrev());
        writer.println(keyCode);
        writer.flush();
    }
       
}
