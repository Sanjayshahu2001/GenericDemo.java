
class Sam<H>
{
	void demo(H g)
	{
		
		System.out.println("value="+g);
	}
	
	/*void demo1(String g1)
	{
		System.out.println("String Name="+g1);
	}
	
	void demo(int a,String g1)
	{
		System.out.println("Name:"+g1);
		System.out.println("Age:"+a);
		
	}*/
	
}
public class Genric {

	public static void main(String[] args) {
		
		Sam<Integer> s= new Sam<Integer>();
		s.demo(40);;
		
		Sam<Float> m=new Sam<Float>();
		m.demo(40.52f);
		
		
		/*Sam s=new Sam();
		
		s.demo("sanjay ",24);*/
		
		/*
		s.demo(50);
		s.demo("Sanjay shahu");
		s.demo(45.4);
		s.demo(42.5f);
		*/
		
	
		
		/* 
		s.demo(50);
		s.demo(40);
		s.demo1("Sanjay shahu");
		s.demo(25, "Sanjay Shahu");
		*/
		
	
			
		
		
		
		
		

	}

}
