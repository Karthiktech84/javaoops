package Arrays;
import java.util.ArrayList;

public class Demo {
public static void main(String[]args) {
	
	/*ArrayList <String>fruits =new ArrayList<>();
	fruits.add("pine apple");
	fruits.add("apple");
	fruits.add("mango");
	
	System.out.println("fruits:"+fruits);
	
	System.out.println("fruits:"+fruits.get(0));
	fruits.set(2,"gua" );
	System.out.println("after update"+ fruits);
	fruits.remove(1);
	System.out.println("after remove"+fruits);
	
	System.out.println("all fruits:");
	
	for(String items:fruits) {
		System.out.println(items);
	}
	if (fruits.contains("gua")) {
		System.out.println("gua is in the list");
	}
	   System.out.println("Total fruits: " + fruits.size());
}
*/	
	
	ArrayList<Integer>employee=new ArrayList<>();
	employee.add(53);
	employee.add(98);
	employee.add(32);
	System.out.println("employee:"+employee);
	System.out.println(employee.get(2));
	employee.add(23);
	System.out.println("after update"+employee);
	employee.set(0,550 );
	System.out.println("after add"+employee);
	employee.remove(1);
	System.out.println("after delete"+employee);
	System.out.println("all employees");
	for(Integer num:employee) {
		System.out.println(num);
	}
	if(employee.contains(23)) {
		System.out.println("23 is in the list");
	}
	System.out.println("total no of employees:"+employee.size());
	
}
}

