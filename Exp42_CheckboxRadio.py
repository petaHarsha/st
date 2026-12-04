import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait

class CheckboxRadioTest(unittest.TestCase):
    def test_checkbox_and_radio_selection(self):
        driver = webdriver.Chrome()
        try:
            driver.get("https://demo.guru99.com/test/radio.html")
            driver.maximize_window()
            checkbox = WebDriverWait(driver, 15).until(
                lambda d: d.find_element(By.ID, "vfb-6-0")
            )
            if not checkbox.is_selected():
                checkbox.click()
            radio = driver.find_element(By.ID, "vfb-7-1")
            if not radio.is_selected():
                radio.click()
            self.assertTrue(checkbox.is_selected())
            self.assertTrue(radio.is_selected())
            print("Checkbox and radio button selected successfully")
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
