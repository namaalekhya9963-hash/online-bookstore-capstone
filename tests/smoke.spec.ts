import { test, expect, Page } from '@playwright/test';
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
  await expect(page.getByText('Fiction filters', { exact: true })).toHaveCount(0);
});

const titles = async (page: Page) =>
  (await page.locator('article.book h3').allTextContents()).sort();

async function applyNonFictionFilters(
  page: Page,
  filters: { format?: string; language?: string; published?: string; rating?: string }
) {
  await page.goto('/books?category=NON_FICTION');
  if (filters.format) await page.getByLabel('Format').selectOption(filters.format);
  if (filters.language) await page.getByLabel('Language').selectOption(filters.language);
  if (filters.published) await page.getByLabel('Publication date').selectOption(filters.published);
  if (filters.rating) await page.getByLabel('Customer rating').selectOption(filters.rating);
  await page.getByRole('button', { name: 'Apply filters' }).click();
}

test('Non-Fiction category shows all four Non-Fiction filter groups', async ({ page }) => {
  await page.goto('/books?category=NON_FICTION');
  await expect(page.getByText('Non-Fiction filters', { exact: true })).toBeVisible();
  await expect(page.getByLabel('Format')).toBeVisible();
  await expect(page.getByLabel('Language')).toBeVisible();
  await expect(page.getByLabel('Publication date')).toBeVisible();
  await expect(page.getByLabel('Customer rating')).toBeVisible();
  await expect(page.getByText('Fiction filters', { exact: true })).toHaveCount(0);
});

test('Non-Fiction format filter returns only matching books', async ({ page }) => {
  await applyNonFictionFilters(page, { format: 'EBOOK' });
  expect(await titles(page)).toEqual(['Cooking the World']);
});

test('Non-Fiction language filter returns only matching books', async ({ page }) => {
  await applyNonFictionFilters(page, { language: 'GERMAN' });
  expect(await titles(page)).toEqual(['Everyday Science']);
});

test('Non-Fiction publication date filter: last 30 days', async ({ page }) => {
  await applyNonFictionFilters(page, { published: 'LAST_30_DAYS' });
  expect(await titles(page)).toEqual(['Everyday Science', 'Money Made Simple']);
});

test('Non-Fiction publication date filter: last 6 months', async ({ page }) => {
  await applyNonFictionFilters(page, { published: 'LAST_6_MONTHS' });
  expect(await titles(page)).toEqual(['A Short History of Maps', 'Everyday Science', 'Money Made Simple']);
});

test('Non-Fiction publication date filter: last year', async ({ page }) => {
  await applyNonFictionFilters(page, { published: 'LAST_YEAR' });
  expect(await titles(page)).toEqual(
    ['A Short History of Maps', 'Cooking the World', 'Everyday Science', 'Money Made Simple']);
});

test('Non-Fiction rating filter: 4 stars and above', async ({ page }) => {
  await applyNonFictionFilters(page, { rating: '4' });
  expect(await titles(page)).toEqual(['A Short History of Maps', 'Everyday Science']);
});

test('Non-Fiction rating filter: 3 stars and above', async ({ page }) => {
  await applyNonFictionFilters(page, { rating: '3' });
  expect(await titles(page)).toEqual(
    ['A Short History of Maps', 'Cooking the World', 'Everyday Science', 'Money Made Simple']);
});

test('Non-Fiction filters combine with AND logic', async ({ page }) => {
  await applyNonFictionFilters(page, { format: 'PAPERBACK', language: 'ENGLISH' });
  expect(await titles(page)).toEqual(['Money Made Simple']);
});

test('Non-Fiction filters with no match show the empty message', async ({ page }) => {
  await applyNonFictionFilters(page, { format: 'AUDIOBOOK', language: 'ENGLISH' });
  expect(await titles(page)).toEqual([]);
  await expect(page.getByText('No books found. Try different search criteria.')).toBeVisible();
});

test('Non-Fiction selections stay selected and Clear resets them', async ({ page }) => {
  await applyNonFictionFilters(page, { format: 'EBOOK', rating: '3' });
  await expect(page.getByLabel('Format')).toHaveValue('EBOOK');
  await expect(page.getByLabel('Customer rating')).toHaveValue('3');
  await page.getByRole('link', { name: 'Clear' }).click();
  await expect(page).toHaveURL(/\/books$/);
  expect((await titles(page)).length).toBe(8);
});

test('Fiction filtering is unchanged', async ({ page }) => {
  await page.goto('/books?category=FICTION&format=EBOOK');
  expect(await titles(page)).toEqual(['River of Stars']);
  await expect(page.getByText('Non-Fiction filters', { exact: true })).toHaveCount(0);
});

test('All categories keeps Fiction-only filtering and leaves Non-Fiction unfiltered', async ({ page }) => {
  await page.goto('/books?format=EBOOK');
  await expect(page.getByText('Fiction filters', { exact: true })).toBeVisible();
  await expect(page.getByText('Non-Fiction filters', { exact: true })).toHaveCount(0);
  expect(await titles(page)).toEqual([
    'A Short History of Maps', 'Cooking the World', 'Everyday Science',
    'Money Made Simple', 'River of Stars', 'Voices of the Past'
  ]);
});
