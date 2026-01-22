package Arrays;

import java.util.ArrayList;

public class Arralist {
	 
	public static void main(String[]args) {
		ArrayList<Integer>list=new ArrayList<>(5);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		list.add(56);
		list.add(95);
		System.out.println(list.contains(95));
		list.remove(0);
		list.set(1, 89899);
		System.out.println(list);
		System.out.println(list.contains(67));//there has no list so out put shows false
	} 

}
