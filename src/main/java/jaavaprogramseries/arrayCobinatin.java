package jaavaprogramseries;

public class arrayCobinatin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,9,5,6};
		int sum= 15;
//		for(int i =0;i<a.length;i++) {
//			for(int j =1+1;j<a.length;j++) {
//				if(a[i]+a[j]==sum) {
//					System.out.println(a[i]+" ,"+a[j]);
		
		        for(int i=0; i<a.length; i++)
		        {
		            for(int j=i+1; j<a.length; j++)
		            {
		                for(int k=j+1; k<a.length; k++)
		                {
		                    if(a[i]+a[j]+a[k]==sum)
		                    {
		                        System.out.println(a[i]+" ,"+a[j]+","+a[k]);
		                        
		                    }
		                    break;
		                }
		                    if(a[i]+a[j]==sum)
		                    {
		                        System.out.println(a[i]+" ,"+a[j]);
		                    }
		                }
		            }
		        }
		    }
//				