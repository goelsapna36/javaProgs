package testPakage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SSLCertificateHandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	String str ="i am sapna hello";
	String  input[]= str.trim().split("\\s+");
	int wordcout = 0;
	for(String word:input ) {
		if(!word.isEmpty()) {
			wordcout++;
		}
	}
	System.out.println(wordcout);
	

	}

}
