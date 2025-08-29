import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import Journal from '../views/Journal.vue'
import Analytics from '../views/Analytics.vue'
import Market from '../views/Market.vue'
import Forum from '../views/Forum.vue'
import Links from '../views/Links.vue'

const routes = [
  { path: '/', component: Dashboard },
  { path: '/journal', component: Journal },
  { path: '/analytics', component: Analytics },
  { path: '/market', component: Market },
  { path: '/forum', component: Forum },
  { path: '/links', component: Links }
]

export default createRouter({
  history: createWebHistory(),
  routes
})