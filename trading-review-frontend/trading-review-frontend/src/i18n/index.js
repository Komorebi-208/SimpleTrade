import { createI18n } from 'vue-i18n'

const messages = {
  en: {
    dashboard: "Dashboard",
    journal: "Journal",
    analytics: "Analytics",
    market: "Market",
    forum: "Forum",
    links: "Links"
  },
  zh: {
    dashboard: "仪表盘",
    journal: "交易簿",
    analytics: "分析",
    market: "行情",
    forum: "论坛",
    links: "资源链接"
  }
}

export default createI18n({
  legacy: false,
  locale: 'zh',
  fallbackLocale: 'en',
  messages
})