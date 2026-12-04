import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

class JavaScriptAlertTest(unittest.TestCase):
    def test_accept_javascript_alert(self):
        driver = webdriver.Chrome()
        try:
            driver.get("https://the-internet.herokuapp.com/javascript_alerts")
            driver.find_element(By.XPATH, "//button[text()='Click for JS Alert']").click()
            alert = WebDriverWait(driver, 10).until(EC.alert_is_present())
            alert.accept()
            result = driver.find_element(By.ID, "result").text
            print("Alert result:", result)
            self.assertIn("You successfully clicked an alert", result)
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
