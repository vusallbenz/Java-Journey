public class MoneySaver {
  public static void main(String[] args) {
  	
  	MoneyModel theModel = new MoneyModel();
    MoneyView theView = new MoneyView(theModel);
  	
    MoneyController theController = new MoneyController(theView,theModel);  
    theView.update();
    theView.setVisible(true);
    
  }
}
