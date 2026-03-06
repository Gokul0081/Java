import java.util.Scanner;
class array{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of items");
		int n = sc.nextInt();
		sc.nextLine();
		String[] ar = new String[n];
		System.out.println("Enter the Items");
		for(int i=0;i<n;i++){
			ar[i]=sc.nextLine();
		}
		String temp;
		for(int i=0;i<n;i++){
			for(int j=i+1;j<n;j++){
				if(ar[i].compareTo(ar[j])>0){
					temp=ar[i];
					ar[i]=ar[j];
					ar[j]=temp;
				}
			}
		}
System.out.println("Sorted array :");
for(String s : ar){
	System.out.println(s);
	}
sc.close();
}
}
