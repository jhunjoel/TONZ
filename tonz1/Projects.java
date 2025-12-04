import java.util.Scanner;
class Projects
{
	public static void main(String[] args)
	{
		Scanner in = new Scanner(System.in);
		int var=1;
		while(var!=0)
		{
			System.out.println("choose 1-56");
			var = in.nextInt();
			switch(var)
			{
				case 1:
					MyFunctions.problemNo1();
					break;
				case 2:
					MyFunctions.problemNo2();
					break;
				case 3:
					MyFunctions.problemNo3();
					break;
				case 0:
					System.out.println("Exit..Thanks for using my program");
					System.exit(0);
					break;
				default:
					System.out.println("Not yet implemented");
					break;
			}
		}
	}

}