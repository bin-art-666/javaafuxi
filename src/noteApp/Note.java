package noteApp;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Note extends JFrame {
	JMenuBar bar;
	JPopupMenu pop;
	JMenu fileMenu;
	JMenu editMenu;
	JMenu formMenu;
	JMenu ViewMenu;
	JMenu HelpMenu;
	JMenuItem creat;
	JMenuItem open;
	JMenuItem save;
	JMenuItem Anothersave;
	JMenuItem setPaper;
	JMenuItem print;
	JMenuItem exit;
	JMenuItem undo1;
	JMenuItem undo2;
	JMenuItem cut1;
	JMenuItem cut2;
	JMenuItem copy1;
	JMenuItem copy2;
	JMenuItem paste1;
	JMenuItem paste2;
	JMenuItem delete1;
	JMenuItem delete2;
	JMenuItem find;
	JMenuItem findnext;
	JMenuItem replace;
	JMenuItem goTo;
	JMenuItem All1;
	JMenuItem All2;
	JMenuItem time;
	JMenuItem nextline;
	JMenuItem font;
	JMenuItem status;
	JMenuItem topic;
	JMenuItem about;
	JTextArea text;
	JTextField field;

	public Note() {
		super("新建文本文档   -记事本");
		this.init();
		this.adds();
		this.setDefaultCloseOperation(3);
	}

	public Note(String str) {
		super(str);
		this.setBounds(500, 200, 500, 300);
		this.init();
		this.adds();
		this.setDefaultCloseOperation(3);
	}

	public void init() {
		this.bar = new JMenuBar();
		this.pop = new JPopupMenu();
		this.fileMenu = new JMenu("文件(F)");
		this.editMenu = new JMenu("编辑(E)");
		this.formMenu = new JMenu("格式(O)");
		this.ViewMenu = new JMenu("查看(V)");
		this.HelpMenu = new JMenu("帮助(H)");
		this.creat = new JMenuItem("新建(N)");
		this.open = new JMenuItem("打开(O)");
		this.save = new JMenuItem("保存(S)");
		this.Anothersave = new JMenuItem("另存为(A)");
		this.setPaper = new JMenuItem("页面设置(U)");
		this.print = new JMenuItem("打印(P)");
		this.exit = new JMenuItem("退出(X)");
		this.undo1 = new JMenuItem("撤销(U)");
		this.undo2 = new JMenuItem("撤销(U)");
		this.cut1 = new JMenuItem("剪切(T)");
		this.cut2 = new JMenuItem("剪切(T)");
		this.copy1 = new JMenuItem("复制(C)");
		this.copy2 = new JMenuItem("复制(C)");
		this.paste1 = new JMenuItem("粘贴(P)");
		this.paste2 = new JMenuItem("粘贴(P)");
		this.delete1 = new JMenuItem("删除(L)");
		this.delete2 = new JMenuItem("删除(L)");
		this.find = new JMenuItem("查找(F)");
		this.findnext = new JMenuItem("查找下一个(N)");
		this.replace = new JMenuItem("替换(R)");
		this.goTo = new JMenuItem("转到(G)");
		this.All1 = new JMenuItem("全选(A)");
		this.All2 = new JMenuItem("全选(A)");
		this.time = new JMenuItem("时间/日期(D)");
		this.nextline = new JMenuItem("不自动换行(W)");
		this.font = new JMenuItem("字体(F)");
		this.status = new JMenuItem("状态栏(S)");
		this.topic = new JMenuItem("帮助(H)");
		this.about = new JMenuItem("关于(A)");
		this.text = new JTextArea();
		this.field = new JTextField("未修改");
		this.field.setEditable(false);
	}

	public void adds() {
		Container con = this.getContentPane();
		con.setLayout(new BorderLayout());
		this.fileMenu.add(this.creat);
		this.fileMenu.add(this.open);
		this.fileMenu.add(this.save);
		this.fileMenu.add(this.Anothersave);
		this.fileMenu.addSeparator();
		this.fileMenu.add(this.setPaper);
		this.fileMenu.add(this.print);
		this.fileMenu.addSeparator();
		this.fileMenu.add(this.exit);
		this.editMenu.add(this.undo1);
		this.editMenu.add(this.cut1);
		this.editMenu.add(this.copy1);
		this.editMenu.add(this.paste1);
		this.editMenu.add(this.delete1);
		this.editMenu.addSeparator();
		this.editMenu.add(this.find);
		this.editMenu.add(this.findnext);
		this.editMenu.add(this.replace);
		this.editMenu.add(this.goTo);
		this.editMenu.addSeparator();
		this.editMenu.add(this.All1);
		this.editMenu.add(this.time);
		this.formMenu.add(this.nextline);
		this.formMenu.add(this.font);
		this.ViewMenu.add(this.status);
		this.HelpMenu.add(this.topic);
		this.HelpMenu.addSeparator();
		this.HelpMenu.add(this.about);
		this.bar.add(this.fileMenu);
		this.bar.add(this.editMenu);
		this.bar.add(this.formMenu);
		this.bar.add(this.ViewMenu);
		this.bar.add(this.HelpMenu);
		con.add(this.bar, "North");
		JScrollPane pan = new JScrollPane(this.text);
		con.add(pan, "Center");
		con.add(this.field, "South");
		this.pop.add(this.undo2);
		this.pop.add(this.cut2);
		this.pop.add(this.copy2);
		this.pop.add(this.paste2);
		this.pop.add(this.delete2);
		this.pop.add(this.All2);
		this.pop.add(new JMenuItem("从又到左的阅读顺序"));
		this.pack();
		this.setSize(500, 300);
		this.setVisible(true);
		this.control();
	}

	public void control() {
		MouseAdapter a = new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getButton() == 3) {
					Note.this.pop.show(Note.this.text, e.getX(), e.getY());
				}

			}
		};
		KeyAdapter b = new KeyAdapter() {
			public void keyTyped(KeyEvent e) {
				Note.this.field.setText("已修改");
			}
		};
		ItemListener c = new ItemListener(this);
		this.text.addMouseListener(a);
		this.text.addKeyListener(b);
		this.creat.addActionListener(c);
		this.open.addActionListener(c);
		this.save.addActionListener(c);
		this.Anothersave.addActionListener(c);
		this.exit.addActionListener(c);
		this.copy1.addActionListener(c);
		this.copy2.addActionListener(c);
		this.paste1.addActionListener(c);
		this.paste2.addActionListener(c);
		this.cut1.addActionListener(c);
		this.cut2.addActionListener(c);
		this.delete1.addActionListener(c);
		this.delete2.addActionListener(c);
		this.undo1.addActionListener(c);
		this.undo2.addActionListener(c);
		this.All1.addActionListener(c);
		this.All2.addActionListener(c);
		this.nextline.addActionListener(c);
		this.time.addActionListener(c);
		this.about.addActionListener(c);
		this.topic.addActionListener(c);
	}
}
