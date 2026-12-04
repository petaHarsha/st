import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

class ArmsInvalidLoginTest(unittest.TestCase):
    def test_invalid_login_message(self):
        driver = webdriver.Chrome()
        try:
            driver.get("http://arms.sse.saveetha.com/")
            driver.maximize_window()
            WebDriverWait(driver, 15).until(
                EC.presence_of_element_located((By.ID, "txtusername"))
            )
            driver.find_element(By.ID, "txtusername").send_keys("invaliduser")
            driver.find_element(By.ID, "txtpassword").send_keys("wrongpass")

            # Verify the login button locator on the live page if this selector differs.
            login_button = driver.find_element(
                By.XPATH,
                "//input[@type='submit' or @value='Login'] | //button[contains(.,'Login')]"
            )
            login_button.click()

            # Wait for a page response, then inspect visible page text.
            WebDriverWait(driver, 10).until(
                lambda d: d.find_element(By.TAG_NAME, "body").text.strip() != ""
            )
            page_text = driver.find_element(By.TAG_NAME, "body").text.lower()
            print("Page response:", page_text)
            self.assertTrue(
                any(word in page_text for word in ["invalid", "incorrect", "failed", "wrong"]),
                "Expected an invalid-login message; inspect the page and update its locator/message."
            )
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
