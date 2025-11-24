import { test, expect } from "@playwright/test";
// @ts-ignore
import data from "./TestData/Testdata.json";

test("Assignment1", async({ page }: { page: any }) =>{

    await page.goto("https://automationexercise.com/");
    await page.waitForTimeout(3000);
    await page.getByRole('link', { name: ' Signup / Login' }).click();
    await page.getByPlaceholder('Name').fill(data.Name);
    await page.getByPlaceholder('Email Address').fill(data.EmailAdress);
    await page.locator('button:has-text("Signup")').click();
    await page.waitForTimeout(2000);
    await page.locator('[value=Mr]').check();
    await page.locator('[id=password]').fill(data.Password);
    await page.locator('[id=first_name]').fill(data.FirstName);
    await page.locator('[id=last_name]').fill(data.LastName);
    await page.locator('[id=address1]').fill(data.Address);
    await page.locator('[id=state]').fill(data.State);
    await page.locator('[id=city]').fill(data.City);
    await page.locator('[id=zipcode]').fill(data.ZipCode);
    await page.locator('[id=mobile_number]').fill(data.MobileNumer);
    await page.locator('button:has-text("Create Account")').click();
    await expect(page.locator('p:has-text("Congratulations! Your new account")')).toBeVisible();
    await page.waitForTimeout(3000);

})


