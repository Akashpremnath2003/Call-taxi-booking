import java.util.*;
class CallTaxi extends Exception
{
	String msg;
	CallTaxi(String msg)
	{
		this.msg=msg;
		System.out.println("Exception:"+msg);
	}
}
class Taxi
{
	int taxno;
	int BookId;
	int customerId;
	char pickupPoint;
	char dropPoint;
	int pickuptime;	
	int dropingtime;
	double fare;
	double total;
	Taxi()
	{
		taxno=0;
		BookId=0;
		customerId=0;
		pickupPoint='A';
		dropPoint='A';
		pickuptime=0;	
		dropingtime=0;
		fare=0;
		total=0;
	}
	Taxi(int taxno,int BookId,int customerId,char pickupPoint,char dropPoint,int pickuptime,int dropingtime,double fare,double total)
	{
		this.taxno=taxno;
		this.BookId=BookId;
		this.customerId=customerId;
		this.pickupPoint=pickupPoint;
		this.dropPoint=dropPoint;
		this.pickuptime=pickuptime;	
		this.dropingtime=dropingtime;
		this.fare=fare;
		this.total=total;
	}
	Taxi(Taxi e)
	{
		this.taxno=e.taxno;
		this.BookId=e.BookId;
		this.customerId=e.customerId;
		this.pickupPoint=e.pickupPoint;
		this.dropPoint=e.dropPoint;
		this.pickuptime=e.pickuptime;	
		this.dropingtime=e.dropingtime;
		this.fare=e.fare;
		this.total=e.total;
	}

	public String toString()
	{
		return taxno+"\t"+BookId+"\t"+customerId+"\t"+pickupPoint+"\t"+dropPoint+"\t"+pickuptime+"\t"+dropingtime+"\t"+fare+"\t"+total;
	}
}
class CallTaxiBooking
{
	Taxi t[];
	int n;
	static int j=0;
	static int bid=123;
	static int cid=234;	
	List<Taxi> book=new ArrayList<>();
	Scanner sc=new Scanner(System.in);
	CallTaxiBooking()
	{	
		t=null;
		n=0;
	}
	CallTaxiBooking(int n)
	{	
		this.n=n;
		t=new Taxi[this.n];
		for(int i=0;i<n;i++)
			t[i]=new Taxi(++j,bid++,cid++,'A','A',0,0,0,0);
	}
	boolean check(char a1)
	{
		return (a1>='A'&&a1<='F');
	}
	void booking()throws Exception
	{
		System.out.println("Enter pickup point:");
		char pickpt=sc.next().charAt(0);
		if(!check(pickpt))
			throw new CallTaxi("value not found exeception");
		System.out.println("Enter drop point:");
		char droppt=sc.next().charAt(0);
		 if(!check(droppt))
			throw new CallTaxi("value not found exeception");
		System.out.println("Enter pickup time:");
		int picktime=sc.nextInt();
		List<Taxi> avail=new ArrayList<>();
		for(Taxi k:t)
			if(k.dropPoint==pickpt)
				avail.add(k);
		if(avail.size()==0)
		{
			for(int i=1;i<t.length;i++)
			{
				for(Taxi k:t)
				{
					if(Math.abs(k.dropPoint-pickpt)==i)
						avail.add(k);
				}
				if(avail.size()>=1)
					break;
			}
		}
		Taxi m=avail.stream().min((x,y)->Double.compare(x.total,y.total)).get();
		m.pickupPoint=pickpt;
		m.dropPoint=droppt;
		m.pickuptime=picktime;
		m.dropingtime=Math.abs(droppt-pickpt)+picktime;
		m.fare=100+((Math.abs(droppt-pickpt)*15)-5)*10;
		m.total+=m.fare;
		book.add(new Taxi(m));
		for(int i=0;i<t.length;i++)
			if(t[i].taxno==m.taxno)
				t[i]=m;		
		System.out.println("Taxi -"+m.taxno+"Alloted");

	}	
	void disp()
	{
		for(Taxi k:book)
			System.out.println(k);
	}
	void disp1()
	{
		for(Taxi k:t)
			System.out.println(k);
	}

}
class Driver
{
	public static void main(String []args)throws Exception
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of taxi:");
		int n=sc.nextInt();	
		int ch;
		CallTaxiBooking cd=new CallTaxiBooking(n);
		do{
			System.out.println("Book--1");
			System.out.println("Display riding details--2");
			System.out.println("Display taxi details--3");
			System.out.println("Exit--4");
			System.out.println("Enter your choice:");		
			ch=sc.nextInt();
			switch(ch)
			{
				case 1:
					cd.booking();
				break;
				case 2:
					cd.disp();
				break;
				case 3:		
					cd.disp1();
				break;
				case 4:
				break;
				default:
					System.out.println("Invalid choice");
			}
		}while(ch!=4);
	}
}


	
	

	
	