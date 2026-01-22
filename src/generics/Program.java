package generics;

public class Program {

	public static void main(String[] args) {
		
		var str = new Generic<String>();
		
		str.addLista("vini");
		str.addLista("ana");
		str.addLista("robson");
		
		str.mostraLista();
		
		//-----------
		
		Integer[] nums = new Integer[3];
		
		for(int i = 1; i <= 3; i++) {
			nums[i-1] = i;
		}
		
		Util.printArray(nums);

	}

}
