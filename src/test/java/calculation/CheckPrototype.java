package calculation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CheckPrototype {

	WebDriver driver;

	@BeforeTest

	public void setUp() {

		driver = new ChromeDriver();
		driver.get("https://testsheepnz.github.io/BasicCalculator.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		;

	}

	@Test

	public void prototype1Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("1");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}

	@Test

	public void prototype1sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("1");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}

	@Test

	public void prototype1mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("1");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test

	public void prototype1div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("1");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test

	public void prototype1concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("1");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);

	}
	@Test
	public void prototype2Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("2");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test
	public void prototype2sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("2");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test

	public void prototype2mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("2");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test

	public void prototype2div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("2");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test

	public void prototype2concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("2");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);

	}
	
	@Test
	public void prototype3Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("3");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);

	}
	
	@Test
	public void prototype3sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("3");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype3mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("3");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype3div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("3");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype3concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("3");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);
	}
	
	@Test
	public void prototype4Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("4");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test
	public void prototype4sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("4");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype4mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("4");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype4div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("4");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype4concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("4");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);
	}
	
	@Test
	public void prototype5Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("5");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test
	public void prototype5sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("5");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype5mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("5");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype5div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("5");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype5concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("5");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);
	}
	
	@Test
	public void prototype6Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("6");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test
	public void prototype6sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("6");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype6mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("6");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype6div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("6");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype6concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("6");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);
	}
	
	@Test
	public void prototype7Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("7");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test
	public void prototype7sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("7");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype7mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("7");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype7div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("7");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype7concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("7");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);
	}
	

	@Test
	public void prototype8Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("8");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Add");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 + input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test
	public void prototype8sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("8");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "11";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Subtract");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 - input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype8mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("8");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Multiply");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 * input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype8div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("8");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Divide");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int input2 = Integer.parseInt(b);
		int expResult = input1 / input2;
		System.out.println(expResult);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);

		Assert.assertEquals(finalResult, expResult);


	}
	
	@Test

	public void prototype8concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("8");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		WebElement secondNum = driver.findElement(By.xpath("//input[@id='number2Field']"));
		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		String b = "10";
		firstNum.clear();
		firstNum.sendKeys(a);
		secondNum.clear();
		secondNum.sendKeys(b);
		operation.selectByVisibleText("Concatenate");
		calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a + b;

		Assert.assertEquals(myresult, finalResult);
	}
	

	@Test
	public void prototype9Add() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("9");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		try {
		driver.findElement(By.xpath("//input[@id='number2Field']"));
		} catch(NoSuchElementException e) {
			
		}

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		//WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		firstNum.clear();
		firstNum.sendKeys(a);
		result.clear();

		operation.selectByVisibleText("Add");
		//calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);
		Assert.assertEquals(input1, finalResult);
	}
	
	@Test
	public void prototype9sub() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("9");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		try {
		driver.findElement(By.xpath("//input[@id='number2Field']"));
		} catch(NoSuchElementException e) {
			
		}

		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));

		//WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));

		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		firstNum.clear();
		firstNum.sendKeys(a);
		result.clear();

		operation.selectByVisibleText("Subtract");
		//calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);
		Assert.assertEquals(input1, finalResult);

	}
	
	@Test

	public void prototype9mul() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("9");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		try {
			driver.findElement(By.xpath("//input[@id='number2Field']"));
			} catch(NoSuchElementException e) {
				
			}		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		//WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "25";
		firstNum.clear();
		firstNum.sendKeys(a);
		result.clear();
		operation.selectByVisibleText("Multiply");
		//calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);
		Assert.assertEquals(input1, finalResult);

	}
	
	@Test

	public void prototype9div() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("9");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		try {
			driver.findElement(By.xpath("//input[@id='number2Field']"));
			} catch(NoSuchElementException e) {
				
			}		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		//WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));

		String a = "250";
		firstNum.clear();
		firstNum.sendKeys(a);
		result.clear();
		operation.selectByVisibleText("Divide");
		//calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);

		int input1 = Integer.parseInt(a);
		int finalResult = Integer.parseInt(myresult);
		System.out.println(finalResult);
		Assert.assertEquals(input1, finalResult);
	}
	
	@Test

	public void prototype9concat() {

		Select protoType = new Select(driver.findElement(By.name("selectBuild")));
		protoType.selectByVisibleText("9");
		WebElement firstNum = driver.findElement(By.xpath("//input[@id='number1Field']"));
		try {
			driver.findElement(By.xpath("//input[@id='number2Field']"));
			} catch(NoSuchElementException e) {
				
			}		Select operation = new Select(driver.findElement(By.xpath("//select[@id='selectOperationDropdown']")));
		//WebElement calculate = driver.findElement(By.xpath("//input[@id='calculateButton']"));
		WebElement result = driver.findElement(By.xpath("//input[@id='numberAnswerField']"));
		

		String a = "250";
		firstNum.clear();
		firstNum.sendKeys(a);
		result.clear();
		operation.selectByVisibleText("Concatenate");
		//calculate.click();
		String myresult = result.getAttribute("value");
		System.out.println(myresult);
		String finalResult = a;
		Assert.assertEquals(myresult, finalResult);
	}
	


	@AfterTest

	public void afterTest() {
		driver.close();
	}
}
