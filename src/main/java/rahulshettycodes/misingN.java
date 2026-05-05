package rahulshettycodes;

public class misingN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]={1,2,4,5,6};
        int exp=a.length+1;
        int total_sum=exp*(exp +1)/2;
        int sum=0;
        for(int i=0; i<a.length; i++)
        {
            sum= sum + a[i];
        }
        System.out.println(total_sum-sum);
    }
}

	
