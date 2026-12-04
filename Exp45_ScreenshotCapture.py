import os
import unittest
from selenium import webdriver

class ScreenshotCaptureTest(unittest.TestCase):
    def test_capture_screenshot(self):
        driver = webdriver.Chrome()
        try:
            driver.get("http://arms.sse.saveetha.com/")
            driver.maximize_window()
            output_folder = os.path.join(os.path.expanduser("~"), "Pictures")
            os.makedirs(output_folder, exist_ok=True)
            screenshot_path = os.path.join(output_folder, "arms_screenshot.png")
            success = driver.save_screenshot(screenshot_path)
            print("Screenshot saved to:", screenshot_path)
            self.assertTrue(success)
            self.assertTrue(os.path.exists(screenshot_path))
        finally:
            driver.quit()

if __name__ == "__main__":
    unittest.main(verbosity=2)
