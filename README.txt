CSA37 Selenium Python Programs - Experiments 36 to 45

INSTALL
1. Install Python 3.10+.
2. Open Command Prompt in this folder.
3. Run: py -m pip install --upgrade selenium
4. Run one experiment: py Exp36_ArmsTitleVerification.py

Chrome must be installed. Selenium 4.6+ includes Selenium Manager, which normally
finds/downloads a compatible driver automatically; you do not normally need to
download chromedriver.exe manually.

IMPORTANT
- These are Python equivalents of the Selenium experiments in the CSA37 lab manual.
- Each file uses Python unittest assertions in place of Java JUnit assertions.
- Experiment 38 is a template because the manual says ARMS has no open registration
  page. Set the real practice form URL and field locators before removing skipTest.
- Experiments 39 and 40 may need locator updates based on the current ARMS website.
  Experiment 40 also requires instructor-approved valid test credentials.
- Public demo websites can change their layout or restrict automation. If a locator
  stops working, inspect the current page and update the locator.
- Use only test accounts and non-sensitive test data.
