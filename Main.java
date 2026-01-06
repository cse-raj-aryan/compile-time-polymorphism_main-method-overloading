
//main method can be overload..compilation will be successful but during execution, JVM will only consider the main method which is having-- 
//--String type arguments.

class Main{
	public static void main(char c)
	{
		System.out.println("main(char)--char argument main method");
	}

	public static void main(String args[])
	{
		System.out.println("String args[]--String argument main method");
	}


	public static void main()
	{
		System.out.println("No argument main method");
	}
}


