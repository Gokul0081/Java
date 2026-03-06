import java.util.Scanner;
class search{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of items");
		int n = sc.nextInt();
		int[] ar = new int[n];
		System.out.println("Enter the Items");
		for(int i=0;i<n;i++){
			ar[i]=sc.nextInt();
		}
		System.out.println("Enter the element to search");
		int key=sc.nextInt();
		boolean found = false;
		for(int i=0;i<n;i++){
			if(ar[i]==key){
				System.out.println("Item found at: " + (i+1));
				
			found = true;
			break;
		}
	}
if(!found){
	System.out.println("Item not found");
	}
sc.close();
}
}
		
