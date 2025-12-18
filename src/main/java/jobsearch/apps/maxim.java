package jobsearch.apps;

public class maxim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1,23,4,5,6};
		int max = 0;
		for(int i=0;i<a.length;i++) {
			if(max>a[i])
				max=a[i];
				
		}
		System.out.println(max);
	}

}
