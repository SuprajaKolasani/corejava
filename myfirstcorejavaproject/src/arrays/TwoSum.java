package arrays;

public class TwoSum {

	public static void main(String[] args) {
		int[] arr= {3,3};
		int target=6;
		
		int first=0;
		int second=0;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]+arr[j]==target) {
					first=j;
					second=i;
					break;
				}
			}
		}
		System.out.println("["+first+","+ second+"]");
	}

}



//public int[] twoSum(int[] nums, int target) {
//    for(int i=0;i<nums.length;i++){
//        for(int j=i+1;j<nums.length;j++){
//            if(nums[i]+nums[j]==target){
//                return new int[] {i, j};
//            }
//        }
//    }
//    return new int[] {};
//}
