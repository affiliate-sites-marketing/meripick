import { SITE_NAME, SITE_SLUG } from '@/constants/site';

export const STORAGE_KEYS = {
  ACCESS_TOKEN: 'meripick_access_token',
  REFRESH_TOKEN: 'meripick_refresh_token',
  USER_DATA: 'meripick_user_data',
  SAVED_DEALS: 'meripick_saved_deals',
  AFFILIATE_UTM: 'meripick_traffic_utm',
} as const;

export const SEO_DEFAULTS = {
  SITE_NAME,
  TAGLINE: 'Smart News & Hot Deals - Save More Daily',
  DEFAULT_TITLE: `${SITE_NAME} - Verified Coupon Codes, Promo Discounts & Tech Reviews 2026`,
  DEFAULT_DESCRIPTION: 'Find 100% verified coupons, promo codes, exclusive deals, and honest shopping reviews to maximize your savings every day.',
  DEFAULT_OG_IMAGE: '/og-default.jpg',
  TWITTER_HANDLE: `@${SITE_SLUG}`,
} as const;

export const UI_CONSTANTS = {
  DEBOUNCE_DELAY_MS: 300,
  TOAST_DURATION_MS: 3000,
  COUPON_POPUP_PARAM: 'offer',
  DEFAULT_PAGE_SIZE: 20,
} as const;
