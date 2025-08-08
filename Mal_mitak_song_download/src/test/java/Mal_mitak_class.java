import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mal_mitak_class {


    WebDriver malmitakdriver;
    String YoutubeBaseURL = "https://www.youtube.com/";
    //String downloadsiteURL = "https://www.youtube.com/"


    @BeforeTest
        public void beforetest()  {

        malmitakdriver = new ChromeDriver();
        malmitakdriver.manage().window().maximize();
        malmitakdriver.get(YoutubeBaseURL);

        System.out.println("Sucsessfully Beforetest Executed");

    }

    @Test
    public void searchsong() throws InterruptedException {


        WebElement Search = malmitakdriver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input"));
        WebElement firstvideoclick = malmitakdriver.findElement(By.xpath("(//a[@id='video-title'])[1]"));



        Search.sendKeys("Mal Mitak Thiyanna - Kasun Kalhara");
        Search.sendKeys(Keys.ENTER);
        firstvideoclick.click();
        Thread.sleep(10000);

        System.out.println("1st Test are Sucsessfully Completed");

    }

    @Test
   public void VideoURL() {

        String VideoURL = malmitakdriver.getCurrentUrl();
        System.out.println("This Song URL is" + VideoURL);


    }

    @AfterTest
    public void Aftertest() throws InterruptedException {

        malmitakdriver.wait(10000);
        malmitakdriver.quit();
    }


}
