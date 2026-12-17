package note;
import javax.swing.*;
import javax.swing.event.UndoableEditEvent;
import javax.swing.event.UndoableEditListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.undo.UndoManager;

import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
                      
public class Notepad
{
static UndoManager u;
static JTextArea txt;
static JMenuBar mb;
static JMenuItem i1,i2,i3,i4,i5,i6,i7,i8,i9;
static JMenu file,edit,view,help;
static JFrame frame;
public static void main(String args[])
{
Font f1 = new Font("Sans Serif",Font.PLAIN,15);
JFileChooser f = new JFileChooser("c:");
JPopupMenu pm = new JPopupMenu("Edit");
JMenuItem m1 = new JMenuItem("Copy");
JSeparator sp1 = new JSeparator();
JMenuItem m2 = new JMenuItem("Cut");
JMenuItem m3 = new JMenuItem("Paste");
JMenuItem m4 = new JMenuItem("Delete");
 u = new UndoManager();
pm.add(m1);
pm.add(sp1);
pm.add(m2);
pm.add(m3);
pm.add(m4);
txt = new JTextArea();

txt.setForeground(Color.black);
txt.setWrapStyleWord(true);
txt.setFont(new Font("Sans Serif",Font.PLAIN,17));


txt.addMouseListener(new MouseAdapter()
{
public void mouseClicked(MouseEvent e)
{
if (e.getButton() == MouseEvent.BUTTON3){
pm.show(txt,e.getX(),e.getY());	
}
}
});

m1.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e){
String str23 = txt.getSelectedText();
Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
StringSelection str45 = new StringSelection(str23);
clip.setContents(str45, str45);
}
});


m2.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e){
String str23 = txt.getSelectedText();
Clipboard clip= Toolkit.getDefaultToolkit().getSystemClipboard();
StringSelection str45 = new StringSelection(str23);
clip.setContents(str45, str45);
txt.replaceRange("",txt.getSelectionStart(),txt.getSelectionEnd());
}
});

m3.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
Transferable content = cb.getContents(null);

if(content != null && content.isDataFlavorSupported(DataFlavor.stringFlavor)) {
try {
	String paste = (String) content.getTransferData(DataFlavor.stringFlavor);
    txt.replaceSelection(paste);
} 
catch(Exception ex) {
ex.printStackTrace();
}
}
}
});



m4.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e){
txt.replaceRange("",txt.getSelectionStart(),txt.getSelectionEnd());
}
});




frame = new JFrame();
mb = new JMenuBar();
file  = new JMenu("File");
edit = new JMenu("Edit");
view = new JMenu("View");
//help = new JMenu("Help");


file.setFont(f1);
edit.setFont(f1);
view.setFont(f1);


i1 = new JMenuItem("New Window");
i2 = new JMenuItem("Open file");
i3 = new JMenuItem("Save as");

i4 = new JMenuItem("Undo");
i5 = new JMenuItem("Redo");
i6 = new JMenuItem("Paste");

i7 = new JMenuItem("Zoom");
i8 = new JMenuItem("Status Bar");
i9 = new JMenuItem("Word Wrap");

i1.setFont(f1);
i2.setFont(f1);
i3.setFont(f1);
i4.setFont(f1);
i5.setFont(f1);
i6.setFont(f1);
i7.setFont(f1);
i8.setFont(f1);
i9.setFont(f1);





txt.addKeyListener(new KeyListener() {

int size = 22;
	@Override
	public void keyPressed(KeyEvent e) {
	

		if(e.getKeyCode() == 107) {
		     if(e.isControlDown()) {
		    	size++;
		    	txt.setFont(new Font("Sans Serif",Font.BOLD,size));
		    	 
		     }
			}
		
		if(e.getKeyCode() == 109) {
		     if(e.isControlDown()) {
		    	size--;
		    	txt.setFont(new Font("Sans Seriff",Font.PLAIN,size));
		    	 
		     }
			}
		
	}
	

	@Override
	public void keyTyped(KeyEvent e) {

		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	
	
	
});


i1.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {

 new Notepad();
}
});

i2.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e){
try {
FileNameExtensionFilter filter = new FileNameExtensionFilter("Text","txt");
f.setFileFilter(filter);
int i = f.showOpenDialog(null);
if(i == JFileChooser.APPROVE_OPTION) {
	File selectedFile = f.getSelectedFile();
	String contents = String.valueOf(selectedFile);
	FileReader fr = new FileReader(contents);
	BufferedReader fbr = new BufferedReader(fr);
	String str = " ";   
    while(str != null){  
     str = fbr.readLine();
     if(str == null) 
    	 break;
    	
     txt.append(str+"\n"); 
    
    }  
fbr.close();
fr.close();
}
}
catch(Exception ex) {
JOptionPane.showMessageDialog(null,ex.toString());
}
}
});

i3.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {

FileNameExtensionFilter filter = new FileNameExtensionFilter("Text","txt","word");
f.addChoosableFileFilter(filter);
f.setFileFilter(filter);
int i = f.showSaveDialog(frame);	
if(i == f.APPROVE_OPTION) {
File n = f.getSelectedFile();
File n2 = new File(n.toString() + ".txt");
try {
	n2.createNewFile();
} catch (IOException e1) {
	// TODO Auto-generated catch block
	e1.printStackTrace();
}
try {
	PrintWriter pw = new PrintWriter(n2);
	String contents = txt.getText();
	pw.print(contents);
	pw.close();
} catch (FileNotFoundException e1) {
	// TODO Auto-generated catch block
	e1.printStackTrace();
}
}
}
});


i4.addActionListener(new ActionListener(){
public void actionPerformed(ActionEvent e) {
try{
	u.undo();
}
catch(Exception ex) {
	
	
}
}	
});
file.add(i1);
file.add(i2);
file.add(i3);


edit.add(i4);
edit.add(i5);
edit.add(i6);

view.add(i7);
view.add(i8);
view.add(i9);

mb.add(file);
mb.add(edit);
mb.add(view);





txt.getDocument().addUndoableEditListener(new UndoableEditListener() {
public void undoableEditHappened(UndoableEditEvent e) {
	u.addEdit(e.getEdit());
	
}	
	
});


JScrollPane sp = new JScrollPane(txt);
frame.setJMenuBar(mb);
frame.add(sp,BorderLayout.CENTER);
frame.setTitle("Notepad--");
frame.setSize(500,500);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
System.out.println(frame.getDefaultCloseOperation());
frame.setVisible(true);

}
}