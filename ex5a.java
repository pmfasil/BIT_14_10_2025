public class ex5a {
	
	public static void main(String[] args) 
	{
		int rows = 5;
		int columns = 5;
		int i = 1, j;
	
		while(i <= rows)
		{
			j = 1;
			
			while(j <= columns)
			{
				System.out.print("*"); 
				j++;
			}
			i++;
			System.out.print("\n"); 
		}	
	}
}