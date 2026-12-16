package arrays;

public class CharArr {

	public static void main(String[] args) {
		
		int[] arr= {3,4,2,9,8};
		
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i] >arr[j]) {
					temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println(    );
		int k=2;
		for(int i=0;i<arr.length;i++) {
			if(i==k)
				System.out.println(arr[i-1]);
		}
		
		
		
		
		
		
//		char c[]= {'a', 'b', 'c'};
//		int a[]= {1,2,3,4,5};
////		c[0]='a';
////		c[1]='b';
////		c[2]='c';
////		c[3]='d';
////		c[4]='e';
//		System.out.println(c);
//		System.out.println(a);
	}

}
