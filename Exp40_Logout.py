"""
Experiment 40: Logout automation.
A valid test account is required. Replace the URL, credentials and
locators with instructor-approved test credentials. Never hard-code
your real password in a shared lab file.
"""
import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

LOGIN_URL = "http://arms.sse.saveetha.com/"
USERNAME = "YOUR_TEST_USERNAME"
PASSWORD = "YOUR_TEST_PASSWORD"

class LogoutAutomationTest(unittest.TestCase):
    def test_logout(self):
        self.skipTest("Add approved test credentials and verify the actual login/logout locators first.")
        driver = webdriver.Chrome()
        try:
            driver.get(LOGIN_URL)
            driver.find_element(By.ID, "txtusername").send_keys(USERNAME)
            driver.find_element(By.ID, "txtpassword").send_keys(PASSWORD)
            driver.find_element(By.XPATH, "//input[@type='submit' or @value='Login']").click()

            # Replace this locator with the actual logout link/button after login.
            logout = WebDriverWait(driver, 15).until(
                EC.element_to_be_clickable((By.LINK_TEXT, "Logout"))
            )
            logout.click()
            WebDriverWait(driver, 10).until(
                EC.visibility_of_element_located((By.ID, "txtusername"))
            )
            self.assertTrue(driver.find_element(By.ID, "txtusername").is_displayed())
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
