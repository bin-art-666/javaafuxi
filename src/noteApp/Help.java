package noteApp;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Help extends JFrame implements ActionListener {
	JLabel help;
	JButton sure;

	public Help() {
		super("关于");
		this.setLayout((LayoutManager)null);
		this.setBounds(400, 300, 370, 150);
		this.help = new JLabel("无页面设置，打印，查找，替换，转到，字体，状态栏功能");
		this.help.setBounds(10, 10, 350, 40);
		this.add(this.help);
		this.sure = new JButton("确定");
		this.sure.setBounds(135, 50, 100, 40);
		this.add(this.sure);
		this.sure.addActionListener(this);
		this.setVisible(true);
	}

	public void actionPerformed(ActionEvent e) {
		this.dispose();
	}
}
