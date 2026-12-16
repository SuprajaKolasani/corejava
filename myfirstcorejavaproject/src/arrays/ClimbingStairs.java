package arrays;

final class ClimbingStairs {

	public static void main(String[] args) {
		
//		int n=3;
//		if(n<=2)
//			System.out.println(n);
//		
//		int prev1=2;
//		int prev2=1;
//		int n3;
//		for(int i=3;i<=n;i++) {
//			n3=prev2+prev1;
//			
//			prev2=prev1;
//			prev1=n3;
//		}
//		
//		System.out.println(prev1);
		
		
		//MaximumNon-adjacentSum
		
//		int[] arr= {2, 7, 9, 3, 1};
//		int previous=0;
//		int secondPrevious=0;
//		
//		for(int i=0;i<arr.length;i++) {
//			int current=Math.max(previous, secondPrevious+arr[i]);
//			
//			secondPrevious=previous;
//			previous=current;
//		}
//		System.out.println(previous);
		
		
		int[] arr= {2, 7, 9, 3, 1};
		int max=0;
		
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=i;j<arr.length;j+=2) {
				sum+=arr[j];
			}
			if(sum>max) {
				max=sum;
			}
		}
		System.out.println(max);
		
		
	}

}
