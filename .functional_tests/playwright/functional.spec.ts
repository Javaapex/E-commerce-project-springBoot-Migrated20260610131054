import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:59902';

test('UI route /views/403.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/403.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/adminhome.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/adminhome.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/adminlogin.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/adminlogin.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/cartproduct.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/cartproduct.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/categories.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/categories.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/displaycustomers.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/displaycustomers.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/index.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/products.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/products.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/productsadd.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/productsadd.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/productsupdate.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/productsupdate.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/register.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/register.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/updateprofile.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/updateprofile.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/uproduct.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/uproduct.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /views/userlogin.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/userlogin.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
