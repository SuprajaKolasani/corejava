package arrays;

import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number of elements: ");
		int n=sc.nextInt();
		
		int[] arr=new int[n];
		System.out.println("Enter the elements:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		int temp=0;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		
		int low=0;
		int high=n-1;
		
		System.out.println("Enter the element to search: ");
		int k=sc.nextInt();
		boolean found=false;
		
		while(low<=high) {
			int mid=(low+high)/2;
			
			if(arr[mid]==k) {
				System.out.println("Element found at index: "+mid);
				found=true;
				break;
			}
			else if(k>arr[mid]) {
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		
		if(!found) {
			System.out.println("Element not found!!");
		}
	}

}
