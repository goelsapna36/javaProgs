package interfaces;

import java.util.HashSet;

public class DuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String names[]= {"Java","JavaScript","Python","Java","c","c","Ruby"};
		for(int i=names.length-1;i>=0;i--) {
			for(int j=i+1;j<names.length;j++) {
				if(names[i].equals(names[j])) {
					System.out.println(names[i]);
				}
				
			}
		}
		//using hashset : time complexty value o(n)
		System.out.println("+++++++++++++++++++++++++++++++++"); 
		HashSet stroe = new HashSet<>();
		for(String name:names) {
			if(stroe.add(name)==false) {
				System.out.println("Duplicate names"+name);
			}
		}

	}

}
