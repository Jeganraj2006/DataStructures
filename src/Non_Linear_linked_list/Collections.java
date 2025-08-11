package Non_Linear_linked_list;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class Collections {
public static void main(String[]args) {
	List<Integer>li=new LinkedList<>();
	List<Integer>ar=new ArrayList<>();
	List<Integer>stack=new Stack<>();
	List<Integer>vec=new Vector<>();
	
	int arr[]= {1,2,3,4,5};
	for (int i:arr) {
		li.add(i);
	}
	int i=0;
	int brr[]=new int[li.size()];
	for(Integer k:li) {
		brr[i]=li.get(i);
		i++;
	}System.out.println();
}
}