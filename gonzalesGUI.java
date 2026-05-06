package gonzales;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class gonzalesGUI extends JFrame {

	
	static JTable table;
	static DefaultTableModel tableModel;
	static JTextField txtGuestName, txtRoomType,
	txtCheckIn, txtCheckOut;
	
	static JButton btnAdd, btnUpdate, btnDelete, btnExit;
	
	public void HotelReservation() {
		setTitle("Hotel Reservation System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
		String[] columns = { "Guest Name", "Room Type", 
				"Check In Date", "Check Out Date"};
		
		tableModel = new DefaultTableModel(columns, 0);
		table = new JTable(tableModel);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setFillsViewportHeight(true);
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(760, 730));
		add(scrollPane, BorderLayout.CENTER);
		
		JPanel inputPanel = new JPanel (new FlowLayout(FlowLayout.LEFT, 10,10));
		
		inputPanel.add(makeFieldPanel("Guest Name", txtGuestName = new JTextField(12)));
		inputPanel.add(makeFieldPanel("Room Type", txtGuestName = new JTextField(12)));
		inputPanel.add(makeFieldPanel("Check In Date", txtGuestName = new JTextField(12)));
		inputPanel.add(makeFieldPanel("Check Out Date", txtGuestName = new JTextField(12)));
		
		JPanel buttonPanel = new JPanel(new GridLayout(4,1,5,5));
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		
			btnAdd = new JButton("Add");
			btnUpdate = new JButton("Update");
			btnDelete= new JButton("Delete");
			btnExit = new JButton("Exit");
			
			buttonPanel.add(btnAdd);
			buttonPanel.add(btnUpdate);
			buttonPanel.add(btnDelete);
			buttonPanel.add(btnExit);
			
			JPanel bottomPanel = new JPanel(new BorderLayout());
			bottomPanel.add(inputPanel, BorderLayout.CENTER);
			bottomPanel.add(inputPanel, BorderLayout.EAST);
			add(bottomPanel, BorderLayout.SOUTH);
			
			btnAdd.addActionListener(e -> addReservation());
			btnUpdate.addActionListener(e -> updateReservation());
			btnDelete.addActionListener(e -> deleteReservation());
			btnExit.addActionListener(e -> System.exit(0));
			
			table.getSelectionModel().addListSelectionListener(e -> {
				if (!e.getValueIsAdjusting()) {
					int row = table.getSelectedRow();
					if (row >= 0) {
						txtGuestName.setText((String) tableModel.getValueAt(row, 0));
						txtRoomType.setText((String) tableModel.getValueAt(row, 1));
						txtCheckIn.setText((String) tableModel.getValueAt(row, 2));
						txtCheckOut.setText((String) tableModel.getValueAt(row, 3));
					}
				}
			});
			
			pack();
			setLocationRelativeTo(null);
			setVisible(true);
		}
	
	private JPanel makeFieldPanel(String label, JTextField field) {
		JPanel panel = new JPanel (new BorderLayout(0,4));
		panel.add(new JLabel(label), BorderLayout.NORTH);
		panel.add(field, BorderLayout.CENTER);
		return panel;
	}
	
	private void addReservation() {
		String name = txtGuestName.getText().trim();
		String room = txtRoomType.getText().trim();
		String checkIn = txtCheckIn.getText().trim();
		String checkOut = txtCheckOut.getText().trim();
		
		if (name.isEmpty() || room.isEmpty() || checkIn.isEmpty() || checkOut.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please Fill in All Fields", "Warning",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
	
		tableModel.addRow(new Object[] {name, room, checkIn, checkOut});
		clearFields();
	}
	private void updateReservation() {
		int row = table.getSelectedRow();
		if (row < 0) {
			JOptionPane.showMessageDialog(this, "Please Select a Row to Update", "WARNING", 
			JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		tableModel.setValueAt(txtGuestName.getText().trim(), row, 0);
		tableModel.setValueAt(txtRoomType.getText().trim(), row, 1);
		tableModel.setValueAt(txtCheckIn.getText().trim(), row, 2);
		tableModel.setValueAt(txtCheckOut.getText().trim(), row, 3);
	}
	private void deleteReservation() {
		int row = table.getSelectedRow();
		if (row < 0) {
			JOptionPane.showMessageDialog(this, "Please select a row to delete", "Warning",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		int confirm = JOptionPane.showConfirmDialog(this, 
				"Deleted reservation for \"" + tableModel.getValueAt(row, 0) + 
				"\"?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
				
			if (confirm == JOptionPane.YES_OPTION) {
				tableModel.removeRow(row);
				clearFields();
			}
	}
		
	private void clearFields() {
		txtGuestName.setText("");
		txtRoomType.setText("");
		txtCheckIn.setText("");
		txtCheckOut.setText("");
		table.clearSelection();
	}
	
	
	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(gonzalesGUI::new);

	}

}
