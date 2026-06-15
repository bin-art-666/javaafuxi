package noteApp;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class About extends JFrame implements ActionListener {
	JLabel about;
	JButton sure;

	public About() {
		super("关于");
		this.setLayout((LayoutManager)null);
		this.setBounds(400, 300, 200, 150);
		this.about = new JLabel("     Java记事本      1.0 beta版");
		this.about.setBounds(10, 10, 180, 40);
		this.add(this.about);
		this.sure = new JButton("确定");
		this.sure.setBounds(50, 50, 100, 40);
		this.add(this.sure);
		this.sure.addActionListener(this);
		this.setVisible(true);
		this.setDefaultCloseOperation(3);
	}

	public void actionPerformed(ActionEvent e) {
		this.dispose();
	}
}
