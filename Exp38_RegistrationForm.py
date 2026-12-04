"""
Experiment 38: Registration form automation.

The lab manual says ARMS does not provide an open registration page and
shows this as a typical-form demonstration. Replace FORM_URL and the
locators below with the registration page and field IDs/names supplied
by your instructor. Do not submit real personal information to demo sites.
"""
import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

FORM_URL = "https://YOUR-REGISTRATION-PAGE-URL"
NAME_LOCATOR = (By.ID, "name")
EMAIL_LOCATOR = (By.ID, "email")
PASSWORD_LOCATOR = (By.ID, "password")
SUBMIT_LOCATOR = (By.ID, "submit")
RESULT_LOCATOR = (By.ID, "success-message")  # change to actual success/error element

class RegistrationFormAutomationTest(unittest.TestCase):
    def test_register_user(self):
        self.skipTest("Set FORM_URL and locators for your actual practice registration form first.")
        driver = webdriver.Chrome()
        try:
            driver.get(FORM_URL)
            driver.find_element(*NAME_LOCATOR).send_keys("Test Student")
            driver.find_element(*EMAIL_LOCATOR).send_keys("student@example.com")
            driver.find_element(*PASSWORD_LOCATOR).send_keys("TestPassword123!")
            driver.find_element(*SUBMIT_LOCATOR).click()
            result = WebDriverWait(driver, 10).until(
                EC.visibility_of_element_located(RESULT_LOCATOR)
            )
            self.assertTrue(result.is_displayed())
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
