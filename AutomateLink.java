package pkg;


import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v138.page.model.NavigatedWithinDocument;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.HashMap;
import java.util.Map;

public class AutomateLink {

	//private static Actions btnclickhere;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 
		   
		//WebDriver driver = new ChromeDriver();
		 ChromeOptions chromeOptions = new ChromeOptions();
		 chromeOptions.setExperimentalOption("prefs", Map.of(
			        "credentials_enable_service", false, // Prevents Chrome from prompting to save passwords
			        "profile.password_manager_enabled", false // Disables the password manager entirely
			    ));
		ChromeDriver driver = new ChromeDriver(chromeOptions);
	
		try {
			
			// chromeOptions.addArguments("--disable-password-manager-leak-detection"); // Disables the leak detection warning
			   
			    
			driver.get("https://the-internet.herokuapp.com/");

			driver.manage().window().maximize();
			WebElement link_ABTesting = driver.findElement(By.linkText("A/B Testing"));
			link_ABTesting.click();
			Thread.sleep(2000);
			
		} catch (InterruptedException e) {
			e.printStackTrace();
			// TODO: handle exception
	}

		driver.navigate().back();
		
		WebElement link_Add_Remove = driver.findElement(By.linkText("Add/Remove Elements"));
		link_Add_Remove.click();


		try {
			WebElement btnAdd = driver.findElement(By.cssSelector("#content > div > button"));
			btnAdd.click();
			Thread.sleep(2000);


		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		try {
			WebElement btnDelete = driver.findElement(By.cssSelector("#elements > button"));
			btnDelete.click();
			Thread.sleep(2000);


		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		try {
			driver.navigate().back();
			Thread.sleep(1000);


		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		try {
			WebElement link_Basic_Auth = driver.findElement(By.linkText("Basic Auth"));
			link_Basic_Auth.click();
			String username = "admin";
			String password = "admin";
			String url = "https://"+username+":"+password+"@https://the-internet.herokuapp.com/basic_auth";
			Thread.sleep(5000);

		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();


		}

		driver.navigate().back();
		try {
			WebElement link_Broken_Images = driver.findElement(By.linkText("Broken Images"));
			link_Broken_Images.click();
			Thread.sleep(1000);

		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		} 
		driver.navigate().back();
		try {
			WebElement link_Challenging_DOM = driver.findElement(By.linkText("Challenging DOM"));
			link_Challenging_DOM.click();
			Thread.sleep(1000);

		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		try {
			
			WebElement btnFoo = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[1]/a[1]"));
			Thread.sleep(1000);
			btnFoo.click();
			System.out.print("btn is clicked");
			Thread.sleep(1000);


		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
				 try {
					 WebElement btnBar = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[1]/a[2]"));
					btnBar.click();
					 
					 Thread.sleep(1000);
					
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();	
				}
				 try {
					 WebElement btnBaz = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div/div[1]/a[3]"));
					btnBaz.click();
					 
					 Thread.sleep(1000);
					
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();	
				}
				 driver.navigate().back();
				 
				 
				///checkbox2 is clicked bydefault
				 try {
					 WebElement link_Checkboxes = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[6]/a"));
					 link_Checkboxes.click();					 
					 Thread.sleep(1000);
					
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				 
				 
				 ///Checkbox1 is clicked
				 try {
					 WebElement link_Checkboxes = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[6]/a"));
				 link_Checkboxes.click();					 
					 Thread.sleep(1000);
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
					
				}
				 WebElement Checkbox1 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/input[1]"));
				 Checkbox1.click();
				 
				 
				 //checkBox2 is not clicked and checkbox1 is  clicked
				 try {
					 WebElement link_Checkboxes = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[6]/a"));
			 link_Checkboxes.click();					 					
			 Thread.sleep(1000);
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				 try {
					 WebElement checkbox1 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/input[1]"));
					 WebElement checkbox2 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/input[2]"));
					 checkbox1.click();
					 checkbox2.click();
					 Thread.sleep(1000);
					
			} catch (InterruptedException e) {
//					// TODO: handle exception
					e.printStackTrace();
					
				}
				
				 driver.navigate().back();

//				 WebElement link_ContextMenu= driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[7]/a"));
//				 link_ContextMenu.click();
				
//				  //  Actions actions = new Actions(driver);////
//				    Actions actions = new Actions(driver);
//				    WebElement dottedBox = driver.findElement(By.id("hot-spot"));
//				    actions.contextClick(dottedBox).perform();
//				    
//				    Alert alert = driver.switchTo().alert();
//				    alert.accept();
				    
				    
				    
//				    try {
//				    	Thread.sleep(2000);
////				    	//dottedBox.click();
////				    	//actions.sendKeys(Keys.ESCAPE).perform();
//				    	WebElement body = driver.findElement(By.xpath("/html/body"));
//				    	body.click();
				    	
						
//					} catch (InterruptedException e) {
//						e.printStackTrace();
////						// TODO: handle exception
//					}
//				    
//				    
//				    
//				   
//				    
//				    try {
//				    	 WebElement pageFooter = driver.findElement(By.id("page-footer"));
//						    pageFooter.click();
//				    	
//				    	 Thread.sleep(8000);
				    	

//				     WebElement anyElement =  driver.findElement(By.className("large-12 columns"));
//				       anyElement.click();
//				    	 actions.moveToElement(driver.findElement(By.id("hot-spot")), 100, 150)
//				           .click()
//				           .perform();
//				    	 Thread.sleep(3000);
//				    	// driver.navigate().back();
//				    	// driver.navigate().back();
//				    	
//						
//					} catch (InterruptedException e) {
////					// TODO: handle exception
//						e.printStackTrace();
//				}
				   
				    
				 //   driver.navigate().back();
//				    try {
//				    	 Thread.sleep(3000);
//				    	 driver.navigate().back();
//				    	// driver.navigate().back();
//				    	
//						
//					} catch (InterruptedException e) {
//						// TODO: handle exception
//						e.printStackTrace();
//					}
//				   driver.navigate().back();
				 //Link Digest Authentication 
				 try {
					 WebElement link_Digest_Authentication = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[8]/a"));
					    link_Digest_Authentication.click();
					    String username = "admin";
						String password = "admin";
						String url = "https://"+username+":"+password+"@https://the-internet.herokuapp.com/digest_auth";
					    Thread.sleep(1000);
					
				} catch (InterruptedException e) {
					// TODO: handle exception
					
					e.printStackTrace();
				}
				 driver.navigate().back();
//				 
				 try {
					 WebElement link_Disappearing_Elements = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[9]/a"));
					    link_Disappearing_Elements.click();
					    Thread.sleep(1000);
					
				} catch (InterruptedException e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				 WebElement btnHome = driver.findElement(By.cssSelector("#content > div > ul > li:nth-child(1) > a"));
				 btnHome.click();
				 driver.navigate().back();
				 WebElement btnAbout = driver.findElement(By.cssSelector("#content > div > ul > li:nth-child(2) > a"));
				 btnAbout.click();
				 driver.navigate().back();
				 WebElement btnContactUS = driver.findElement(By.cssSelector("#content > div > ul > li:nth-child(3) > a"));
				 btnContactUS.click();
				 driver.navigate().back();
				 WebElement btnPortfolio = driver.findElement(By.cssSelector("#content > div > ul > li:nth-child(4) > a"));
				 btnPortfolio.click();
				 driver.navigate().back();
				 driver.navigate().back();
//				
//				 
				 WebElement link_Drag_Drop = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[10]/a"));
				 link_Drag_Drop.click();
				 Actions actions = new Actions(driver);
				 WebElement blockA = driver.findElement(By.id("column-a")); 
				 WebElement blockB = driver.findElement(By.id("column-b")); 
				 actions.dragAndDrop(blockA, blockB).build().perform();
				 driver.navigate().back();
				 
				 WebElement link_DropDown = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[11]/a"));
				 link_DropDown.click();
				 WebElement dropDown = driver.findElement(By.id("dropdown"));
				 dropDown.click();
				 try {
					 Select select = new Select(dropDown);
				        select.selectByValue("1"); 
				        Thread.sleep(1000);
					
				} catch (InterruptedException e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				 Select select = new Select(dropDown);
			        select.selectByValue("2");
			     driver.navigate().back();  
				try {
					WebElement link_dynamic_Content = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[12]/a"));
				     link_dynamic_Content.click();
				     driver.navigate().refresh();
				     WebElement btnclickhere= driver.findElement(By.xpath("//*[@id=\"content\"]/div/p[2]/a"));
				     btnclickhere.click();
				     Thread.sleep(1000);
					
				} catch (InterruptedException e) {
					// TODO: handle exception
					e.printStackTrace();
				} 
			     
				driver.get("https://the-internet.herokuapp.com/"); 
				
				
				try {
					
					WebElement link_dynamic_Control = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[13]/a"));
				
			    link_dynamic_Control.click();
			    Thread.sleep(1000);
					
				} catch (InterruptedException e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				
				WebElement checkbox = driver.findElement(By.xpath("//*[@id=\"checkbox\"]/input"));
				checkbox.click();
				WebElement btnRemove = driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/button"));
				btnRemove.click();
				try {
					Thread.sleep(5000);
					WebElement btnAdd = driver.findElement(By.xpath("/html/body/div[2]/div/div[1]/form[1]/button"));
					btnAdd.click();
					Thread.sleep(5000);
					WebElement checkbox1 = driver.findElement(By.id("checkbox"));
					checkbox1.click();
					Thread.sleep(5000);
					WebElement Enable = driver.findElement(By.xpath("//*[@id=\"input-example\"]/button"));
					Enable.click();
					Thread.sleep(5000);
					WebElement textbox = driver.findElement(By.xpath("//*[@id=\"input-example\"]/input"));
					textbox.sendKeys("Madhur Nigam");
					Thread.sleep(5000);
					WebElement Disable = driver.findElement(By.xpath("//*[@id=\"input-example\"]/button"));
					Disable.click();
					Thread.sleep(5000);
				}catch(InterruptedException e) {
					e.printStackTrace();
					
				}
				driver.navigate().back();
				
				WebElement link_dynamic_Loading = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[14]/a"));
				link_dynamic_Loading.click();
				WebElement link_example1 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a[1]"));
				link_example1.click();
				WebElement btnStart = driver.findElement(By.cssSelector("#start > button"));
				btnStart.click();
				driver.navigate().back();
				WebElement link_example2 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a[2]"));
				link_example2.click();
				WebElement btnStart2 = driver.findElement(By.cssSelector("#start > button"));
				btnStart2.click();
				driver.navigate().back();
				driver.navigate().back();
//
				WebElement link_entry_Ad = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[15]/a"));
				link_entry_Ad.click();
				
					WebElement btnClose = driver.findElement(By.xpath("//*[@id=\"modal\"]/div[2]/div[3]/p"));
					Thread.sleep(4000);
					btnClose.click();
					driver.navigate().back();
				
				
				
//				WebElement link_exit_Intent = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[16]/a"));
//				link_exit_Intent.click();
//			    Actions actions = new Actions(driver);
//			    // Move the mouse to a coordinate outside the visible viewport (e.g., top-left corner of the screen)
//			    try {
//			    	Thread.sleep(5000);
//			    //	actions.moveByOffset(0, 0).perform(); // This moves the mouse to the top-left of the current element (or screen if no element is specified)
//				   actions.moveByOffset(1000, 1000).perform(); // Move slightly outside the viewport to trigger the exit intent
//			    				    	
//				} catch (Exception e) {
//					// TODO: handle exception
//					e.printStackTrace();
//				}
				
					
					WebElement link_file_download = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[17]/a"));
					link_file_download.click();
					WebElement link_downLoad = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a[1]"));
					link_downLoad.click();
				    driver.navigate().back();
//				try {
//						WebElement link_file_upload =  driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[18]/a"));
//					    link_file_upload.click();
//					    
//					    WebElement fileInput = driver.findElement(By.id("file-upload"));
//					    
//					    File uploadFile = new File("C:\\Users\\lenovo\\Downloads\\pink-rose-on-pink.jpg"); 
//					    String absolutePath = uploadFile.getAbsolutePath();
//					    fileInput.sendKeys(absolutePath);
//					    
//					    WebElement uploadButton = driver.findElement(By.id("file-submit"));
//					    uploadButton.click();
//					     
//					} catch (Exception e) {
//						// TODO: handle exception
//						e.printStackTrace();
//					}
//				driver.navigate().back();
//		
//					try {
//						Thread.sleep(8000);
//						 WebElement dropTarget = driver.findElement(By.id("drag-drop-upload")); // Or other locator
//						    File fileToUpload = new File("C:\\Users\\lenovo\\Downloads\\pink-rose-on-pink.jpg"); // Replace with your file path
//						    String absolutePath = fileToUpload.getAbsolutePath();
//						  //  Actions actions = new Actions(driver);
//						    WebElement fileInput = driver.findElement(By.xpath("/html/body/div[2]/div/div[2]")); // Locate the hidden file input
//						    fileInput.sendKeys(absolutePath);
//						 WebElement fileInput1 = driver.findElement(By.cssSelector("input[type='file']"));
//
//						// upload file directly
//						fileInput1.sendKeys("C:\\\\Users\\\\lenovo\\\\Downloads\\\\pink-rose-on-pink.jpg");
//						    
//						
//					} catch (Exception e) {
//						// TODO: handle exception
//						e.printStackTrace();
//					}
		WebElement link_floating_Menu =  driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[19]/a"));
	    link_floating_Menu.click();
	    driver.navigate().back();
	    WebElement link_forget_Password =  driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[20]/a"));
	    link_forget_Password.click();
	    WebElement email =	driver.findElement(By.id("email"));
	   try {

		    email.sendKeys("nigammadhur@gmail.com");
		    WebElement btnRetrievePass = driver.findElement(By.cssSelector("#form_submit > i"));
		    btnRetrievePass.click();
		   
		    Thread.sleep(2000);
		    driver.navigate().back();
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	    
	   driver.navigate().back();	
	   
//	   WebElement link_form_Authentication =  driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[21]/a"));
//	   link_form_Authentication.click();	
//	   WebElement userName =	driver.findElement(By.id("username"));
//	   userName.sendKeys("tomsmith");
//	   WebElement passWord = driver.findElement(By.id("password"));
//	   passWord.sendKeys("SuperSecretPassword!");
//	   WebElement btnLogin = driver.findElement(By.cssSelector("#login > button > i"));
//	   btnLogin.click();
//	   
//	   try {
//		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));
//		   wait.until(ExpectedConditions.alertIsPresent());
//		   Alert alert = driver.switchTo().alert();
//		   alert.accept(); 
//		   Thread.sleep(1000);
//
//		   System.out.print("Alert is present    ");
//		   Alert alert1 = driver.switchTo().alert();
//		   alert1.accept();
//	} catch (InterruptedException e) {
//		
//		e.printStackTrace();
//		System.out.print("Alert is not present");
//		// TODO: handle exception
//	}
//	  
//	   WebElement btnLogout = driver.findElement(By.cssSelector("#content > div > a"));
//	   btnLogout.click();
	   
		WebElement link_frames = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[22]/a"));
		link_frames.click();
	    WebElement btnNestedFrames = driver.findElement(By.cssSelector("#content > div > ul > li:nth-child(1) > a"));
        btnNestedFrames.click();
        driver.navigate().back();
        WebElement btnIframes = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/a"));
        btnIframes.click();
        try {
        	WebElement btnClose1 = driver.findElement(By.xpath("/html/body/div[4]/div/div/button/div/svg"));
            btnClose1.click();
            driver.navigate().back();
            Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
        
        
        driver.navigate().back();
        driver.navigate().back();
		
		
		////Geolocation
        WebElement link_geoLocation = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[23]/a"));
        link_geoLocation.click();
        WebElement btnWhereAmi = driver.findElement(By.xpath("//*[@id=\"content\"]/div/button"));
        btnWhereAmi.click();
       
        Map<String, Object> prefs = new HashMap<>();

        // 1 means allow, 2 means block
        prefs.put("profile.default_content_setting_values.geolocation", 1); 
        chromeOptions.setExperimentalOption("prefs", prefs);

        
        try {
        	Thread.sleep(2000);
        	WebElement link_SeeitOngoogle = driver.findElement(By.linkText("See it on Google"));
            link_SeeitOngoogle.click();
            Thread.sleep(5000);
        	driver.navigate().back();
        	driver.navigate().back();
        }catch(InterruptedException e) {
        	e.printStackTrace();
        }
        
        
        //Slider
        
        WebElement horizontalSliderClick = driver.findElement(By.linkText("Horizontal Slider"));
        horizontalSliderClick.click();
        WebElement slider = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/input"));
        Actions actions1 = new Actions(driver);
     // To move a horizontal slider 50 pixels to the right
        actions1.dragAndDropBy(slider, 50, 0).build().perform();
        driver.navigate().back();
        
		//hover image and then click view profile
        WebElement hover = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[25]/a"));
        hover.click();
        try {
        	 WebElement imageElement = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/img")); 
             Actions mouseHover = new Actions(driver);
             mouseHover.moveToElement(imageElement).perform();	     
             WebElement viewProfileLink = driver.findElement(By.linkText("View profile"));
             viewProfileLink.click();
             Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
       
		driver.navigate().back();
		
		WebElement imageElement2 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/img")); 
		try {
			Actions mouseHover2 = new Actions(driver);
	        mouseHover2.moveToElement(imageElement2).perform();	     
	        WebElement viewProfileLink2 = driver.findElement(By.linkText("View profile"));
	        viewProfileLink2.click();
	        Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
        
		driver.navigate().back();
		
		WebElement imageElement3 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[3]/img")); 
		try {
			Actions mouseHover3= new Actions(driver);
	        mouseHover3.moveToElement(imageElement2).perform();	     
	        WebElement viewProfileLink3 = driver.findElement(By.linkText("View profile"));
	        viewProfileLink3.click();
	        Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
        
		driver.navigate().back();
		driver.navigate().back();
		
		//INPUTS
		WebElement inputs = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[27]/a"));
		inputs.click();
		try {
			WebElement inputNumbers = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/input"));
			inputNumbers.sendKeys("0123456789");
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
			
		}
		
		driver.navigate().back();
		
		//JQuery_UI_Menus
		
//		WebElement JQuery_UI_Menus= driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[28]/a"));
//		JQuery_UI_Menus.click();
//		WebElement enabled = driver.findElement(By.xpath("//*[@id=\"ui-id-3\"]/a"));
//		enabled.click();
//		Thread.sleep(1000);
//////		Select select = new Select(enabled);
//////		select.selectByValue("Downloads");
//		
//		WebElement downloads = driver.findElement(By.linkText("Downloads"));
//		downloads.click();
//		
//////		WebElement downloads = driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div/ul/li[2]/ul/li[1]/a"));
//////		downloads.click();
//		Thread.sleep(1000);
//		WebElement downloads_PDF = driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div/ul/li[2]/ul/li[1]/ul/li[1]/a"));
//		downloads_PDF.click();
//		
//		enabled.click();
//		Thread.sleep(1000);
//		downloads.click();
//		WebElement download_CSV = driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div/ul/li[2]/ul/li[1]/ul/li[2]/a"));
//		download_CSV.click();
//		Thread.sleep(1000);
//		enabled.click();
//		downloads.click();
//		WebElement download_EXCEL = driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div/ul/li[2]/ul/li[1]/ul/li[3]/a"));
//		download_EXCEL.click();
//		Thread.sleep(1000);
//		enabled.click();
//		WebElement Back_to_JQuery_UI = driver.findElement(By.xpath("//*[@id=\"ui-id-8\"]/a"));
//		Back_to_JQuery_UI.click();
//		WebElement btnMenu = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/ul/li/a"));
//		btnMenu.click();
//		driver.get("https://the-internet.herokuapp.com/");
//		
		
		
		
		//JAVASCRIPTS ALERTS
		WebElement javaScripts_Alert = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[29]/a"));
		javaScripts_Alert .click();
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Thread.sleep(3000);
//		
		Alert alertwindow = driver.switchTo().alert();
		System.out.println("The message is displayed on alert :" +alertwindow.getText());
		alertwindow.sendKeys("Welcome");
		alertwindow.accept();
		driver.navigate().back();
		
		
		//JavaScripts_onload_event_error
		WebElement JavaScripts_onload_event_error = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[30]/a"));
		JavaScripts_onload_event_error.click();
		Thread.sleep(2000);
		driver.navigate().back();
//		
//		//Key_Presses
		WebElement Key_Presses= driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[31]/a"));
		Key_Presses.click();
		Thread.sleep(2000);
		WebElement  target= driver.findElement(By.xpath("//*[@id=\"target\"]"));
		target.sendKeys("1234567910qwertyuiopasdfghjklzxcvbnm");
		Thread.sleep(2000);
		driver.navigate().back();
//		
//		//Large & Deep DOM 
		WebElement Large_Deep_DOM = driver.findElement(By.cssSelector("#content > ul > li:nth-child(32) > a"));
		Large_Deep_DOM.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//	        // Scroll to the bottom of the page
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(2000);
	        driver.navigate().back();
	        
	        WebElement Multiple_Windows = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[33]/a"));
	        Multiple_Windows.click();   
			WebElement click_NewWindow = driver.findElement(By.cssSelector("#content > div > a"));
			click_NewWindow.click(); 
			 String mainWindowHandle = driver.getWindowHandle();
//
//		        // Step 5: Get all window handles
		        Set<String> allWindows = driver.getWindowHandles();
//
//		        // Step 6: Switch to the new window and close it
		        for (String handle : allWindows) {
		            if (!handle.equals(mainWindowHandle)) {
		                driver.switchTo().window(handle);
		                System.out.println("Switched to new window: " + driver.getTitle());
		                Thread.sleep(2000);
		                driver.close(); // Close the new window
		                System.out.println("New window closed.");
		            }
		        }

//		        // Step 7: Switch back to main window
		        driver.switchTo().window(mainWindowHandle);
		        System.out.println("Back to main window: " + driver.getTitle());
		        
		        driver.navigate().back();
		        
		        WebElement Nested_Frames = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[34]/a"));
		        Nested_Frames.click();
		        driver.navigate().back();
		        
		        WebElement Notification_Messages = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[35]/a"));
		        Notification_Messages.click();
		        WebElement click_here = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p/a"));
		        click_here.click();
		        driver.navigate().back();
		        Thread.sleep(1000);
		        driver.navigate().back();
//		        
//		        
		        WebElement Redirect_Link = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[36]/a"));
		        Redirect_Link.click();
		        WebElement reDirect = driver.findElement(By.id("redirect"));
		        reDirect.click();
		        WebElement list_of_codes = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p[1]/a"));
		        list_of_codes.click();
		        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		        Thread.sleep(2000);
		        driver.navigate().back();
		        WebElement code_200 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/a"));
		        code_200.click();
		        WebElement statusCode_list = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p/a"));
		        statusCode_list.click();
		        WebElement code_301 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/a"));
		        code_301.click();
		        WebElement statusCode_list1 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p/a"));
		        statusCode_list1.click();
		        WebElement code_404= driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/a"));
		        code_404.click();
		        driver.findElement(By.xpath("//*[@id=\"content\"]/div/p/a")).click(); // find again

		        // ---- Code 500 ----
		        WebElement code_500 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[4]/a"));
		        code_500.click();
		        driver.findElement(By.xpath("//*[@id=\"content\"]/div/p/a")).click();

		        driver.navigate().to("https://the-internet.herokuapp.com/redirector");
		        driver.navigate().to("https://the-internet.herokuapp.com/");
		        
		        
		        
		        WebElement Secure_File_Download = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[37]/a"));
		        Secure_File_Download.click();
		        String username = "admin";
		        String password = "admin";
		        String url = "https://"+username+":"+password+"@the-internet.herokuapp.com/download_secure";
		        driver.get(url);
		        WebElement File_Download = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a[15]"));
		        File_Download.click();
		        Thread.sleep(5000);
		        driver.get("https://the-internet.herokuapp.com/");

		        
		        WebElement Shadow_DOM = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[38]/a"));
		        Shadow_DOM.click();
		        driver.navigate().back();
		        
		        WebElement Shifting_Content = driver.findElement(By.xpath("//*[@id=\"content\"]/ul/li[39]/a"));
		        Shifting_Content.click();
		        WebElement Example1_MenuElement = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a[1]"));
		        Example1_MenuElement.click();
		        WebElement random_Reload = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p[2]/a"));
		        random_Reload.click();
		        WebElement pixel_shift = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p[3]/a"));
		        pixel_shift.click();
		        WebElement both_Together = driver.findElement(By.xpath("//*[@id=\"content\"]/div/p[4]/a"));
		        both_Together.click();
		        driver.get("https://the-internet.herokuapp.com/shifting_content");
		        driver.navigate().back();
		        

		        
	}
	
}
