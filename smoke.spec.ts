import { test, expect } from '@playwright/test';
test('home page opens and books can be browsed', async ({ page }) => {
  await page.goto('/');
  await expect(page.getByRole('heading', { name: 'Find your next great read' })).toBeVisible();
  await page.getByRole('link', { name: 'Browse books' }).first().click();
  await expect(page.getByRole('heading', { name: 'Book catalogue' })).toBeVisible();
  await expect(page.getByText('The Silent Garden')).toBeVisible();
});
test('Fiction filter controls are visible for Fiction category', async ({ page }) => {
  await page.goto('/books?category=FICTION');
  await expect(page.getByText('Fiction filters')).toBeVisible();
  await expect(page.getByLabel('Format')).toBeVisible();
});
test('Non-Fiction category does not show Fiction filters', async ({ page }) => {
  await page.goto('/books?category=NON_FICTION');
  await expect(page.getByText('Fiction filters')).toHaveCount(0);
});
