package noteApp;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class ItemListener implements ActionListener {
	JFileChooser chooser = new JFileChooser();
	Note n;
	public static boolean nextLineBool;

	public ItemListener(Note n) {
		this.n = n;
		nextLineBool = false;
	}

	public void actionPerformed(ActionEvent e) {
		JMenuItem temp = (JMenuItem)e.getSource();
		if (temp == this.n.creat) {
			this.create();
		}

		if (temp == this.n.open) {
			this.openfile();
		}

		if (temp == this.n.save) {
			this.save();
		}

		if (temp == this.n.Anothersave) {
			this.saveAs();
		}

		if (temp == this.n.exit) {
			this.exit();
		}

		if (temp == this.n.copy1 || temp == this.n.copy2) {
			this.copy();
		}

		if (temp == this.n.paste1 || temp == this.n.paste2) {
			this.paste();
		}

		if (temp == this.n.cut1 || temp == this.n.cut2) {
			this.cut();
		}

		if (temp == this.n.undo1 || temp == this.n.undo2) {
			this.undo();
		}

		if (temp == this.n.delete1 || temp == this.n.delete2) {
			this.delete();
		}

		if (temp == this.n.All1 || temp == this.n.All2) {
			this.seleteAll();
		}

		if (temp == this.n.nextline) {
			if (!nextLineBool) {
				this.n.nextline.setText("自动换行(W)");
				nextLineBool = true;
				this.n.text.setLineWrap(true);
			} else {
				this.n.nextline.setText("不自动换行(W)");
				nextLineBool = false;
				this.n.text.setLineWrap(false);
			}
		}

		if (temp == this.n.time) {
			Date date = new Date(System.currentTimeMillis());
			DateFormat df = DateFormat.getDateTimeInstance(2, 2, Locale.CHINA);
			String dt = df.format(date);
			int pos = this.n.text.getCaretPosition();
			this.n.text.insert(dt, pos);
		}

		if (temp == this.n.about) {
			new About();
		}

		if (temp == this.n.topic) {
			new Help();
		}

	}

	private void create() {
		if (this.isfileSave()) {
			this.n.text.setText("");
		} else {
			int status = JOptionPane.showConfirmDialog((Component)null, "是否将更改保存", "记事本", 1);
			if (status == 0) {
				this.save();
			}

			if (status != -1) {
				return;
			}

			this.n.text.setText("");
		}

	}

	private void openfile() {
		if (this.isfileSave()) {
			this.open();
		} else {
			int status = JOptionPane.showConfirmDialog((Component)null, "是否将更改保存", "记事本", 1);
			if (status == 0) {
				this.save();
			}

			if (status != 1) {
				return;
			}

			this.open();
		}

	}

	private void open() {
		int status = this.chooser.showOpenDialog((Component)null);
		if (status == 0) {
			File file = this.chooser.getSelectedFile();

			try {
				BufferedReader bin = new BufferedReader(new FileReader(file));
				this.n.setTitle(file.toString());
				this.n.text.setText("");
				this.n.field.setText("未修改");

				String line;
				while((line = bin.readLine()) != null) {
					this.n.text.append(line);
					this.n.text.append("\n");
				}
			} catch (IOException var5) {
				JOptionPane.showMessageDialog((Component)null, var5.toString(), (String)null, 0);
			}
		}

	}

	private void save() {
		File file = new File(this.n.getTitle());
		if (!file.exists()) {
			this.saveAs();
		} else {
			try {
				BufferedWriter buf = new BufferedWriter(new FileWriter(file));
				buf.write(this.n.text.getText());
				buf.close();
				this.n.field.setText("未修改");
			} catch (IOException var3) {
				JOptionPane.showMessageDialog((Component)null, var3.toString(), (String)null, 0);
			}
		}

	}

	private void saveAs() {
		int status = this.chooser.showSaveDialog((Component)null);
		if (status == 0) {
			File file = this.chooser.getSelectedFile();
			this.n.setTitle(file.toString());

			try {
				file.createNewFile();
				this.save();
			} catch (IOException var4) {
				JOptionPane.showMessageDialog((Component)null, var4.toString(), (String)null, 0);
			}
		}

	}

	private void exit() {
		if (this.isfileSave()) {
			System.exit(0);
		} else {
			int status = JOptionPane.showConfirmDialog((Component)null, "是否将更改保存", "记事本", 1);
			if (status == 0) {
				this.save();
			}

			if (status != 2) {
				return;
			}

			System.exit(0);
		}

	}

	private boolean isfileSave() {
		return this.n.field.getText().equals("未修改");
	}

	private void copy() {
		this.n.text.copy();
	}

	private void paste() {
		this.n.field.setText("已修改");
		this.n.text.paste();
	}

	private void cut() {
		this.n.field.setText("已修改");
		this.n.text.cut();
	}

	private void delete() {
		this.n.field.setText("已修改");
		int start = this.n.text.getSelectionStart();
		int end = this.n.text.getSelectionEnd();
		this.n.text.replaceRange("", start, end);
	}

	private void undo() {
	}

	private void seleteAll() {
		this.n.text.selectAll();
	}
}
