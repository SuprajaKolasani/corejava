package arrays;

public class ConsecutiveOnes {

	public static void main(String[] args) {
		int[] arr= {1,1,0,1,1,1,1,1,2};
		int maxCount=0;
		int currCount=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==1) {
				currCount++;
				
				if(currCount>maxCount) {
					maxCount=currCount;
				}
			}
			else {
				currCount=0;
			}
		}
		System.out.println(maxCount);
	}

}
