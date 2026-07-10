package matin;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.JFrame;

public class Swing extends JFrame implements MouseListener , MouseMotionListener
{
	public Swing()
	{
		super("test frame");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//حتما باید نوشته شود تا بعد از هر بار اجرا رم تخلیه شود.
		this.setLayout(new FlowLayout());
		this.setSize(new Dimension(400 , 400)); // اندازه برنامه
		this.setLocation(100, 100); //فاصله از گوشه به صورت x and y
		
		this.addMouseListener(this);
		this.addMouseMotionListener(this);
		this.setVisible(true);
	}
	
	public static void main (String []args)
	{
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
