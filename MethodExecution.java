public class MethodExecution 
{
	public static void main(String[] args) 
	{
		System.out.println("Main Method started");
		m1();
		System.out.println("Main Method Ended");
	}
	    public static void m1()
	{
        System.out.println("M1 Method stared");
		m2();
		System.out.println("M1 Method Ended");
	}
	public static void m2()
	{
		int x = 100;
	  System.out.println("M2 Method body:"+x);	
	}
}
