import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;

public class MoneyView extends JFrame{
  private MoneyModel theModel;

	private JLabel amountLabel = new JLabel("Amount:");
  private JLabel totalLabel = new JLabel("Total Saving:");
	private JLabel totalSaving = new JLabel("");
  private JTextField savingAmount = new JTextField(10);
	private JButton saveButton = new JButton("Save");
  	
	MoneyView(MoneyModel model){
		this.theModel = model;
		
		JPanel panel = new JPanel();
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(400, 150);
		panel.setLayout(new GridBagLayout()); 

    GridBagConstraints constraints = new GridBagConstraints();
    constraints.anchor = GridBagConstraints.WEST;
    constraints.insets = new Insets(10, 10, 10, 10);

    constraints.gridx = 0;
    constraints.gridy = 0;     
    panel.add(totalLabel, constraints);

    constraints.gridx = 1;
    constraints.gridy = 0;    
    panel.add(totalSaving, constraints);
     
    constraints.gridx = 0;
    constraints.gridy = 1;     
    panel.add(amountLabel, constraints);
     
    constraints.gridx = 1;
    constraints.gridy = 1;   
    panel.add(savingAmount, constraints);

    constraints.gridx = 2;
    constraints.gridy = 1;   
    panel.add(saveButton, constraints);

		this.add(panel);
	}
	
	public int getSavingAmount(){
		return Integer.parseInt(savingAmount.getText());
	}
	
	public void update(){
		totalSaving.setText(Integer.toString(theModel.getTotalSaving()));
	}
	
	void addSaveListener(ActionListener listener){
		saveButton.addActionListener(listener);
	}
}
