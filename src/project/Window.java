package project;

import java.awt.EventQueue;
import java.awt.Dimension;
import java.awt.Cursor;
import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JComboBox;

/**
 * This Class Contains all the GUI components. <b> Window</b>
 *
 * @author Prathamesh
 *
 */
public class Window {

	private JFrame frmEmployeeManagementSystem;
	private JTable table;
	private JTextField fnametxt;
	private JTextField mnametxt;
	private JTextField lnametxt;
	private JTextField salarytxt;
	private JTextField addresstxt;
	private JScrollPane scrollbar;
	private DefaultTableModel dm;
	@SuppressWarnings("rawtypes")
	private JComboBox comboBox;
	private Operations op;
	private JLabel idtxt;
	private JSpinner agespin;
	private JButton deletebtn;
	private JButton updatebtn;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Window window = new Window();
					window.frmEmployeeManagementSystem.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Window() {
		op = new Operations();
		initialize();
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	private void initialize() {
		frmEmployeeManagementSystem = new JFrame();
		frmEmployeeManagementSystem.getContentPane().setBackground(new Color(245, 247, 250));
		frmEmployeeManagementSystem.getContentPane().setLayout(null);
		frmEmployeeManagementSystem.setResizable(false);
		frmEmployeeManagementSystem.setIconImage(
				new ImageIcon("D:\\Code\\Java Programs\\Java Tutorial\\src\\project\\employee.png").getImage());

		JLabel lblNewLabel = new JLabel("Employee Management System");
		lblNewLabel.setForeground(new Color(33, 37, 41));
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
		lblNewLabel.setBackground(new Color(245, 247, 250));
		lblNewLabel.setBounds(266, 10, 503, 69);
		frmEmployeeManagementSystem.getContentPane().add(lblNewLabel);

		dm = new DefaultTableModel();
		String[] columns = { "ID", "First Name", "Middle Name", "Last Name", "Age", "Address", "Salary", "Post Name" };
		for (String col : columns) {
			dm.addColumn(col);
		}
		table = new JTable(dm) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int rowIndex, int colIndex) {
				return false; // Disallow the editing of any cell
			}
		};
		table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
		table.getTableHeader().setBackground(new Color(33, 150, 243));
		table.getTableHeader().setForeground(Color.WHITE);
		table.getTableHeader().setBorder(BorderFactory.createEmptyBorder());
		table.getTableHeader().setReorderingAllowed(false);
		table.getTableHeader().setResizingAllowed(false);
		table.getTableHeader().getColumnModel().setColumnSelectionAllowed(false);

		table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		table.setForeground(new Color(33, 33, 33));
		table.setBackground(Color.WHITE);
		table.setGridColor(new Color(230, 230, 230));
		table.setSelectionBackground(new Color(187, 222, 251));
		table.setSelectionForeground(Color.BLACK);
		table.setRowHeight(32);
		table.setShowVerticalLines(false);
		table.setShowHorizontalLines(true);
		table.setIntercellSpacing(new Dimension(0, 1));

		table.getColumnModel().getColumn(2).setPreferredWidth(100);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		table.setDragEnabled(false);
		update();
		table.addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
			}

			@Override
			public void mousePressed(MouseEvent e) {
			}

			@Override
			public void mouseExited(MouseEvent e) {
			}

			@Override
			public void mouseEntered(MouseEvent e) {
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				updatebtn.setEnabled(true);
				deletebtn.setEnabled(true);
				setTexts();
			}
		});
		scrollbar = new JScrollPane(table);
		scrollbar.setBounds(440, 89, 531, 540);
		scrollbar.setBackground(new Color(230, 230, 250));
		scrollbar.setBorder(new LineBorder(Color.black, 2, true));
		frmEmployeeManagementSystem.getContentPane().add(scrollbar);

		RoundedButton addbtn = new RoundedButton("ADD EMPLOYEE");
		addbtn.setToolTipText("adds the employee to the system");
		addbtn.setForeground(new Color(255, 255, 255));
		addbtn.setBackground(new Color(46, 125, 50));
		addbtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
		addbtn.setBounds(120, 586, 203, 43);
		addbtn.setBorder(BorderFactory.createEmptyBorder());
		addbtn.setFocusPainted(false);
		addbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		frmEmployeeManagementSystem.getContentPane().add(addbtn);
		addbtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					if (validate()) {
						Employee em = new Employee(fnametxt.getText(), mnametxt.getText(), lnametxt.getText(),
								addresstxt.getText(), Integer.parseInt(salarytxt.getText()),
								(Integer) agespin.getValue(), comboBox.getSelectedItem().toString());
						if (op.addEmployees(em)) {
							JOptionPane.showConfirmDialog(frmEmployeeManagementSystem,
									"Added the Employee Successfully", "Success", JOptionPane.OK_CANCEL_OPTION,
									JOptionPane.INFORMATION_MESSAGE);
							cleartxts();
							update();
						}
					} else {
						JOptionPane.showMessageDialog(frmEmployeeManagementSystem, "One or More Field is blank",
								"Error", JOptionPane.ERROR_MESSAGE);
					}
				} catch (NumberFormatException nn) {
					JOptionPane.showConfirmDialog(frmEmployeeManagementSystem, "Salary Must be Number not Alphabet",
							"Error", JOptionPane.OK_CANCEL_OPTION, JOptionPane.ERROR_MESSAGE);
				}
			}

		});

		deletebtn = new RoundedButton("DELETE");
		deletebtn.setToolTipText("Deletes the employee details");
		deletebtn.setForeground(new Color(255, 255, 255));
		deletebtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
		deletebtn.setBackground(new Color(198, 40, 40));
		deletebtn.setBounds(10, 535, 203, 43);
		deletebtn.setBorder(BorderFactory.createEmptyBorder());
		deletebtn.setFocusPainted(false);
		deletebtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		frmEmployeeManagementSystem.getContentPane().add(deletebtn);
		deletebtn.setEnabled(false);
		deletebtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				int yesorno = JOptionPane.showConfirmDialog(frmEmployeeManagementSystem,
						String.format("Are You Sure You want delete ?\n Employee ID : %s", idtxt.getText()),
						"Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
				if (yesorno == 0) {
					if (op.deleteemp(idtxt.getText())) {
						JOptionPane.showMessageDialog(frmEmployeeManagementSystem, "Successfully Deleted ", "Success",
								JOptionPane.INFORMATION_MESSAGE);
						cleartxts();
						update();
					} else {
						JOptionPane.showConfirmDialog(frmEmployeeManagementSystem, "Some Error Occured !!", "Error",
								JOptionPane.OK_CANCEL_OPTION, JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});

		updatebtn = new RoundedButton("UPDATE");
		updatebtn.setToolTipText("Updates the employee details");
		updatebtn.setForeground(new Color(255, 255, 255));
		updatebtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
		updatebtn.setBackground(new Color(2, 136, 209));
		updatebtn.setBounds(221, 535, 203, 43);
		updatebtn.setBorder(BorderFactory.createEmptyBorder());
		updatebtn.setFocusPainted(false);
		updatebtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		frmEmployeeManagementSystem.getContentPane().add(updatebtn);
		updatebtn.setEnabled(false);
		updatebtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Employee em = new Employee(fnametxt.getText(), mnametxt.getText(), lnametxt.getText(),
							addresstxt.getText(), Integer.parseInt(salarytxt.getText()), (Integer) agespin.getValue(),
							comboBox.getSelectedItem().toString(), idtxt.getText());
					if (op.updateemp(em)) {
						JOptionPane.showConfirmDialog(frmEmployeeManagementSystem, "Updated Successfully", "Success",
								JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
						cleartxts();
						update();
					} else {
						JOptionPane.showConfirmDialog(frmEmployeeManagementSystem, "Some Error Occured !!", "Error",
								JOptionPane.OK_CANCEL_OPTION, JOptionPane.ERROR_MESSAGE);
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showConfirmDialog(frmEmployeeManagementSystem, "Salary Must be Number not Alphabet",
							"Error", JOptionPane.OK_CANCEL_OPTION, JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		JLabel idlbl = new JLabel("ID :");
		idlbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		idlbl.setBounds(127, 113, 53, 26);
		frmEmployeeManagementSystem.getContentPane().add(idlbl);

		JLabel fnamelbl = new JLabel("First Name :");
		fnamelbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		fnamelbl.setBounds(34, 160, 142, 26);
		frmEmployeeManagementSystem.getContentPane().add(fnamelbl);

		JLabel mnamelbl = new JLabel("Middle Name :");
		mnamelbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		mnamelbl.setBounds(10, 202, 170, 26);
		frmEmployeeManagementSystem.getContentPane().add(mnamelbl);

		JLabel lnamelbl = new JLabel("Last Name :");
		lnamelbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lnamelbl.setBounds(34, 251, 139, 26);
		frmEmployeeManagementSystem.getContentPane().add(lnamelbl);

		JLabel agelbl = new JLabel("Age :");
		agelbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		agelbl.setBounds(110, 293, 70, 26);
		frmEmployeeManagementSystem.getContentPane().add(agelbl);

		JLabel salarylbl = new JLabel("Salary :");
		salarylbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		salarylbl.setBounds(87, 335, 90, 26);
		frmEmployeeManagementSystem.getContentPane().add(salarylbl);

		JLabel addresslbl = new JLabel("Address :");
		addresslbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		addresslbl.setBounds(70, 381, 115, 26);
		frmEmployeeManagementSystem.getContentPane().add(addresslbl);

		JLabel postlbl = new JLabel("Posting as :");
		postlbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
		postlbl.setBounds(45, 428, 142, 26);
		frmEmployeeManagementSystem.getContentPane().add(postlbl);

		RoundedButton clrbtn = new RoundedButton("CLEAR");
		clrbtn.setToolTipText("Clears the form");
		clrbtn.setBackground(new Color(117, 117, 117));
		clrbtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
		clrbtn.setBounds(120, 479, 211, 42);
		clrbtn.setBorder(BorderFactory.createEmptyBorder());
		clrbtn.setFocusPainted(false);
		clrbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		frmEmployeeManagementSystem.getContentPane().add(clrbtn);
		clrbtn.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				cleartxts();
			}
		});

		idtxt = new JLabel(".....");
		idtxt.setFont(new Font("Segoe UI", Font.BOLD, 18));
		idtxt.setBounds(180, 113, 244, 26);
		frmEmployeeManagementSystem.getContentPane().add(idtxt);

		fnametxt = new JTextField();
		fnametxt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		fnametxt.setBackground(Color.WHITE);
		fnametxt.setForeground(new Color(33, 33, 33));
		fnametxt.setCaretColor(new Color(33, 33, 33));
		fnametxt.setBorder(BorderFactory.createCompoundBorder(
				new LineBorder(new Color(200, 200, 200), 1, true),
				BorderFactory.createEmptyBorder(6, 10, 6, 10)
		));
		fnametxt.setBounds(180, 149, 244, 35);
		frmEmployeeManagementSystem.getContentPane().add(fnametxt);
		fnametxt.setColumns(10);

		lnametxt = new JTextField();
		lnametxt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lnametxt.setBackground(Color.WHITE);
		lnametxt.setForeground(new Color(33, 33, 33));
		lnametxt.setCaretColor(new Color(33, 33, 33));
		lnametxt.setBorder(BorderFactory.createCompoundBorder(
				new LineBorder(new Color(200, 200, 200), 1, true),
				BorderFactory.createEmptyBorder(6, 10, 6, 10)
		));
		lnametxt.setColumns(10);
		lnametxt.setBounds(180, 242, 244, 35);
		frmEmployeeManagementSystem.getContentPane().add(lnametxt);

		salarytxt = new JTextField();
		salarytxt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		salarytxt.setBackground(Color.WHITE);
		salarytxt.setForeground(new Color(33, 33, 33));
		salarytxt.setCaretColor(new Color(33, 33, 33));
		salarytxt.setBorder(BorderFactory.createCompoundBorder(
				new LineBorder(new Color(200, 200, 200), 1, true),
				BorderFactory.createEmptyBorder(6, 10, 6, 10)
		));
		salarytxt.setColumns(10);
		salarytxt.setBounds(180, 326, 244, 35);
		frmEmployeeManagementSystem.getContentPane().add(salarytxt);

		addresstxt = new JTextField();
		addresstxt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		addresstxt.setBackground(Color.WHITE);
		addresstxt.setForeground(new Color(33, 33, 33));
		addresstxt.setCaretColor(new Color(33, 33, 33));
		addresstxt.setBorder(BorderFactory.createCompoundBorder(
				new LineBorder(new Color(200, 200, 200), 1, true),
				BorderFactory.createEmptyBorder(6, 10, 6, 10)
		));
		addresstxt.setColumns(10);
		addresstxt.setBounds(180, 372, 244, 35);
		frmEmployeeManagementSystem.getContentPane().add(addresstxt);


		agespin = new JSpinner();
		agespin.setModel(new SpinnerNumberModel(18, 18, 60, 1));
		agespin.setFont(new Font("Serif", Font.PLAIN, 22));
		agespin.setBounds(180, 287, 70, 32);
		frmEmployeeManagementSystem.getContentPane().add(agespin);

		comboBox = new JComboBox(op.addPosting().toArray());
		comboBox.setFont(new Font("Serif", Font.PLAIN, 22));
		comboBox.setBounds(180, 417, 240, 40);
		comboBox.setEditable(false);

		frmEmployeeManagementSystem.getContentPane().add(comboBox);
		frmEmployeeManagementSystem.setTitle("Employee Management System");
		frmEmployeeManagementSystem.setBounds(100, 100, 995, 676);
		frmEmployeeManagementSystem.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

	private void cleartxts() {
		deletebtn.setEnabled(false);
		updatebtn.setEnabled(false);
		idtxt.setText("....");
		fnametxt.setText(null);
		mnametxt.setText(null);
		lnametxt.setText(null);
		salarytxt.setText(null);
		agespin.setModel(new SpinnerNumberModel(18, 18, 60, 1));
		addresstxt.setText(null);
		comboBox.setSelectedIndex(0);
	}

	@SuppressWarnings("rawtypes")
	private void update() {
		dm.setRowCount(0);
		try {
			ArrayList<Vector> ll = op.showAllEmps();
			for (int i = 0; i < ll.size(); i++) {
				dm.addRow(ll.get(i));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setTexts() {
		int rowindex = table.getSelectedRow();
		idtxt.setText((String) table.getValueAt(rowindex, 0));
		fnametxt.setText((String) table.getValueAt(rowindex, 1));
		mnametxt.setText((String) table.getValueAt(rowindex, 2));
		lnametxt.setText((String) table.getValueAt(rowindex, 3));
		int intial = Integer.valueOf(table.getValueAt(rowindex, 4).toString());
		agespin.setModel(new SpinnerNumberModel(intial, 18, 60, 1));
		addresstxt.setText(table.getValueAt(rowindex, 5).toString());
		comboBox.setSelectedItem(table.getValueAt(rowindex, 7).toString());
		salarytxt.setText(table.getValueAt(rowindex, 6).toString());

	}

	private boolean validate() {
		if (fnametxt.getText().isBlank() || lnametxt.getText().isBlank() || addresstxt.getText().isBlank()
				|| mnametxt.getText().isBlank() || salarytxt.getText().isBlank()) {

			return false;
		}
		return true;
	}
}
