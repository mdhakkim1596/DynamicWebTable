package DynamicTableAssignment;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TableAssignment {

	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--headless=new");
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.iplt20.com/points-table/men/2025");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		By iplTableLocatore = By.xpath("//table[@class='ih-td-tab']");
		WebElement iplTable = wait.until(ExpectedConditions.visibilityOfElementLocated(iplTableLocatore));

		By tbodyLocator = By.id("pointsdata");
		WebElement tbody = iplTable.findElement(tbodyLocator);

		By tableRowLocator = By.tagName("tr");
		List<WebElement> tableRow = tbody.findElements(tableRowLocator);
		System.out.println("Number of Row in the table: " + tableRow.size());

		List<Team> teamList = new ArrayList<Team>();
		for (WebElement tableData : tableRow) {

			By tdataLocator = By.tagName("td");
			List<WebElement> tdata = tableData.findElements(tdataLocator);

//			for(WebElement row :tdata) {
//				String text = row.getText();
//				System.out.println(text);

			double nrr = Double.parseDouble(tdata.get(7).getText());
			int pts = Integer.parseInt(tdata.get(10).getText());

			Team team = new Team(tdata.get(0).getText(), tdata.get(2).getText(), nrr, pts);
			teamList.add(team);
//				System.out.println(team);

//			}
		}

//		for(Team data:teamList) {
//			System.out.println(data);
//		}	

//		teamList.stream().map(i -> i.getTeam())   
//				.forEach(i -> System.err.println(i));

		int maxPoints = teamList.stream().mapToInt(i -> i.getPts()).max().orElse(0);
		System.out.println(maxPoints);

		teamList.stream().filter(i -> i.getPts() == maxPoints).map(i -> i.getTeam())
				.forEach(i -> System.out.println(i));

		Team maxTeamPoint = teamList.stream().filter(i -> i.getPts() == maxPoints)
				.max(Comparator.comparingDouble(i -> i.getNrr())).orElse(null);
		System.out.println(maxTeamPoint);
	}
}
