package CHAPTER1;

public class ARRAY {

	public static void main(String[] args) {
		int []a= {10,20,30,40};
		int[][]b= {{100,200,300,300}};
		
		for (int i=0;i<a.length;i++)
		{
			for(int j =0;j<a.length;j++)
			 System.out.println("the elements of array are :"+a[i]);
		}
        for(int i=0;i<b.length;i++)
       for(int j=0;i<b.length;j++) 	
        {
        	System.out.println("the elements of array are:"+b[i][j]);
        }
	}

}
