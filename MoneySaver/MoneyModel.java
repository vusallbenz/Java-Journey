public class MoneyModel {
	
	private int totalSaving = 0;

	public void addSaving(int amount){
		totalSaving = totalSaving + amount;
	}
	
	public int getTotalSaving(){
		return totalSaving;
	}
}
