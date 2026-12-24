import test, { expect } from "@playwright/test";


test("Inpute component", async({page})=>{
    await page.goto("https://www.selenium.dev/selenium/web/formPage.html");
    await page.locator("#email").fill("abc@gmail.com");
    await page.locator("#age").fill("9999999999");
    await page.locator('[value="Hello there"]').click();
    await expect(page.locator("#greeting")).toHaveText("Success!");
})

test("DropDown component", async({page})=>{
    await page.goto("https://www.selenium.dev/selenium/web/formPage.html");
})

// Build-in locators

test("Build in locators", async({page})=>{
    await
})

