import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MoneyController {
	
	private MoneyView theView;
	private MoneyModel theModel;
	
	public MoneyController(MoneyView theView, MoneyModel theModel) {
		this.theView = theView;
		this.theModel = theModel;
    //Set listener to handle on-click event of the Save button 
		this.theView.addSaveListener(new SaveListener());
	}
	
	class SaveListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			int savingAmount = 0;
			
			savingAmount = theView.getSavingAmount();					
		  theModel.addSaving(savingAmount);
		  theView.update();
    }
	}
}
