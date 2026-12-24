import test from "@playwright/test";


//to Group test case 
// test.describe("Test Suite 1", () => {

//     test("This is 1st test", () => {

//     })

//     test("This is 2nd test", () => {

//     })

//     test("This is 3rd test", () => {

//     })

// })


test("This is 1st test", async ({page}) => {
    await page.goto('https://playwright.dev/')
})
