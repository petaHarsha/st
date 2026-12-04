import unittest
from selenium import webdriver
from selenium.webdriver.support.ui import WebDriverWait

class ArmsTitleVerificationTest(unittest.TestCase):
    def test_verify_arms_title(self):
        driver = webdriver.Chrome()  # Selenium Manager manages the driver
        try:
            driver.get("http://arms.sse.saveetha.com/")
            WebDriverWait(driver, 20).until(
                lambda d: d.execute_script("return document.readyState") == "complete"
            )
            title = driver.title
            print("Website Title:", title)
            self.assertTrue(title.strip(), "ARMS page title should not be empty")
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
