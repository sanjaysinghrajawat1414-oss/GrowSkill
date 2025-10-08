package testng1day;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;





public class day1 {

	
		// TODO Auto-generated method stub
  @BeforeSuite
  public void bsuite()
  {
	  System.out.println("before suite");
  }
  @BeforeTest
  public void bTest()
  {
	  System.out.println("before Test");
  }
  @BeforeClass
  public void bClass()
  {
	  System.out.println("before Class");
  }
  @BeforeMethod
  public void bMethod()
  {
	  System.out.println("before Method");
  }
  @Test
  public void t1()
  {
	  System.out.println("t1");
  }
  @Test
  public void t2()
  {
	  System.out.println("t2");
  }
  @AfterMethod
  public void aMethod()
  {
	  System.out.println("after Method");
  }
  @AfterClass
  public void aclass()
  {
	  System.out.println("after class");
  }
  @AfterTest
  public void aTest()
  {
	  System.out.println("after Test");
  }
  @AfterSuite
  public void asuite()
  {
	  System.out.println("after suite");
  }
  
  
	}


