package arrays;

import java.util.Arrays;

public class MinPlatforms {

	public static void main(String[] args) {
//		int[] arrival = {900, 940, 950, 1100, 1500, 1800};
//        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};
//        
//        int maxPlatforms=0;
//        
//        for(int i=0;i<arrival.length;i++) {
//        	int platforms=1;
//        	for(int j=0;j<departure.length;j++) {
//        		if(arrival[i]<=departure[j] && arrival[i]>=arrival[j] && i!=j) {
//        			platforms++;
//        		}
//        	}
//        	if(platforms>maxPlatforms) {
//        		maxPlatforms=platforms;
//        	}
//        }
//        System.out.println(maxPlatforms);

//		String num = "1432219";
//		int k = 3;
//
//		StringBuilder result = new StringBuilder(num);
//
//		for (int i = 0; i < k; i++) {
//			for (int j = 0; j < num.length() - 1; j++) {
//				if (result.charAt(j) < result.charAt(j + 1)) {
//					result.deleteCharAt(j);
//					break;
//				}
//			}
//		}
//		System.out.println(result);
		

        int[] arr = {1, 4, 3, 2, 2, 1, 9};
        int k = 3;

        for (int x = 0; x < k; x++) {

            for (int j = 0; j < arr.length - 1; j++) {

                if (arr[j] < arr[j + 1]) {

                    for (int i = j; i < arr.length - 1; i++) {
                        arr[i] = arr[i + 1];
                    }

                    break;
                }
            }
        }

        for (int i = 0; i < arr.length - k; i++) {
            System.out.print(arr[i]);
        }
	}

}
