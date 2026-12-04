import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.common.keys import Keys
from selenium.webdriver.support.ui import WebDriverWait

class GoogleSearchAutomationTest(unittest.TestCase):
    def test_google_search(self):
        driver = webdriver.Chrome()
        try:
            driver.get("https://www.google.com/")
            search_box = WebDriverWait(driver, 15).until(
                lambda d: d.find_element(By.NAME, "q")
            )
            search_box.send_keys("Saveetha School of Engineering" + Keys.ENTER)
            WebDriverWait(driver, 15).until(
                lambda d: "Saveetha" in d.title
            )
            print("Search page title:", driver.title)
            self.assertIn("Saveetha", driver.title)
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
