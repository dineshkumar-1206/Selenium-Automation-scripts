Selenium WebDriver Automation Scripts

A Maven-based Java automation repository demonstrating core Selenium WebDriver concepts, element locator strategies, and browser/OS-level user interactions. Built as part of hands-on Software Test Engineering practice.

Tech Stack & Tools

• Language: Java (JavaSE-1.8)
• Automation Tool: Selenium WebDriver
• Build Tool: Apache Maven (pom.xml)
• IDE: Eclipse IDE
• Version Control: Git & GitHub

Project Structure

Show Code
Download diagram SVG

Key Concepts Covered

• WebDriver Methods: Launching browsers, navigating URLs, fetching page titles/URLs, and managing browser sessions.
• Locator Strategies: Identifying web elements reliably using ID, Name, ClassName, TagName, LinkText, PartialLinkText, CSS Selectors, and Absolute/Relative XPath.
• WebElement Interactions: Performing clicks, entering text, simulating keyboard shortcuts (Keys class copy-paste actions), and handling OS-level events (Robot class).

How to Run Locally

1. Clone the repository:bash
git clone https://github.com/yourusername/Selenium_scripts.git
Use code with caution.
2. Import into Eclipse:
	• Open Eclipse -> File -> Import -> Maven -> Existing Maven Projects.
	• Select the cloned Selenium_scripts folder and click Finish.
3. Update Maven Dependencies:
	• Right-click the project -> Maven -> Update Project (Alt + F5).
4. Execute a Script:
	• Open any .java file under src/test/java/, right-click inside the editor, and select Run As -> Java Application.
