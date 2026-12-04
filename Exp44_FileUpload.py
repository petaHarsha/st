import os
import tempfile
import unittest
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait

class FileUploadTest(unittest.TestCase):
    def test_file_upload(self):
        # Create a small sample file for this demonstration.
        with tempfile.TemporaryDirectory() as folder:
            file_path = os.path.join(folder, "sample.txt")
            with open(file_path, "w", encoding="utf-8") as f:
                f.write("Sample file for Selenium upload test.")

            driver = webdriver.Chrome()
            try:
                driver.get("https://the-internet.herokuapp.com/upload")
                driver.find_element(By.ID, "file-upload").send_keys(file_path)
                driver.find_element(By.ID, "file-submit").click()
                uploaded = WebDriverWait(driver, 10).until(
                    lambda d: d.find_element(By.ID, "uploaded-files").text
                )
                print("Uploaded file:", uploaded)
                self.assertIn("sample.txt", uploaded)
            finally:
                driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
