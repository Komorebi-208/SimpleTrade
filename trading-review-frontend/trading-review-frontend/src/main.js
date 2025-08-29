import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import i18n from './i18n'
import './assets/them.css'

// 自动跟随系统暗色
const prefersDark = window.matchMedia('(prefers-color-scheme: dark)')
function applyDarkMode(dark) {
    document.documentElement.classList.toggle('dark', dark)
}
applyDarkMode(prefersDark.matches)
prefersDark.addEventListener('change', e => applyDarkMode(e.matches))

createApp(App).use(router).use(createPinia()).use(ElementPlus).use(i18n).mount('#app')
