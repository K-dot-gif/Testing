package org.pnbpages;

import org.PNB.PnbBaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pnbloginpage extends PnbBaseClass  {
	
	//Login Page Element Loctors
	
	
	@FindBy(xpath="//*[@id='valspn']")
    WebElement invalidUsernameErrorMessage;
	
	@FindBy(xpath="//*[@id='valspn']")
    WebElement invalidPasswordErrorMessage;
	
	
	
	
		@FindBy(xpath="//input[@id='userid']")
	    WebElement UserIDTextbox;
		
		
		@FindBy(xpath="//input[@id='passwd']")
	    WebElement UserPasswordTextbox;
		
		
		@FindBy(xpath="(//button[@type='button'])")
	    WebElement LoginButton;
		
		
		@FindBy(xpath="//*[@id='userIderr']")
	    WebElement LoginErrorMessage;
		
		@FindBy(xpath="//*[@id='passWderr']")
	    WebElement PasswordErrorMessage;
		
		
		
		//Homepage locators
		
		
		@FindBy(xpath="/html/body/div[4]/div[1]/div/div[2]/div[1]")
	    WebElement LoginInfo;
		
		@FindBy(xpath="(//i[@class='fa fa-power-off fa-2x'])")
	    WebElement LogoutButton;
		
		
		
		public void PnbloginPage(){
	  	PageFactory.initElements(driver, this);
	    }
		
		
		
		  //Set user name in textbox

	    public void setUserName(String strUserName){

	       	        
	      UserIDTextbox.sendKeys(strUserName);

	    }

	    //Set password in password textbox

	    public void setPassword(String strPassword){

	          
	       UserPasswordTextbox.sendKeys(strPassword); 

	    }

	    //Click on login button

	    public WebElement clickLogin(){

	      
	    return	LoginButton;
	    }

	
	   
	    
	    //Get the title of Login Page

	    public String LoginHomepageTitle(){
	    	
	    //	wait = new WebDriverWait(driver,20);	
	    	
	     return    LoginInfo.getText();

	    }
	    
	    
	    public WebElement clickLogout(){
	    	
	    	
	    	    	
			return LogoutButton;
		    }
	    
	    
	    
	    public String UserIdErrorMessage(){
	    	
		     return    LoginErrorMessage.getText();

		}
	    
	    
	    public String PasswordErrorMessage(){
	   
		 return    PasswordErrorMessage.getText();

		}
	    
		
	    public String invalidUsernameErrorMessage(){
	    	
	   	 return    invalidUsernameErrorMessage.getText();

	   	}
	    
		public String invalidPasswordErrorMessage(){
	    	
		   	 return    invalidPasswordErrorMessage.getText();

		   	}
	    
	    
	    

}



