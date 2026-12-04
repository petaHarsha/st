import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import Select, WebDriverWait

class DropdownSelectionTest(unittest.TestCase):
    def test_select_by_visible_text(self):
        driver = webdriver.Chrome()
        try:
            driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select")
            WebDriverWait(driver, 15).until(
                lambda d: d.find_element(By.ID, "iframeResult")
            )
            driver.switch_to.frame("iframeResult")
            dropdown = driver.find_element(By.NAME, "cars")
            select = Select(dropdown)
            select.select_by_visible_text("Saab")
            selected = select.first_selected_option.text
            print("Selected option:", selected)
            self.assertEqual("Saab", selected)
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
