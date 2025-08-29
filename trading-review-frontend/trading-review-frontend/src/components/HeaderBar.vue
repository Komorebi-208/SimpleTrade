<template>
  <div style="display:flex;align-items:center;justify-content:space-between;">
    <div style="font-weight:700;">{{$t(routeTitle[$route.path] || 'dashboard')}}</div>
    <div style="display:flex;gap:12px;align-items:center">
      <el-select v-model="lang" size="small" style="width:110px" @change="switchLang">
        <el-option label="中文" value="zh"/>
        <el-option label="English" value="en"/>
      </el-select>

      <el-switch
          v-model="dark"
          size="small"
          active-text="Dark"
          inactive-text="Light"
          @change="toggleDark"
      />
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useI18n } from 'vue-i18n'

const { locale } = useI18n()
const lang = ref(locale.value)
function switchLang(v){ locale.value = v }

const dark = ref(document.documentElement.classList.contains('dark'))
function toggleDark(v){
  document.documentElement.classList.toggle('dark', v)
}

const routeTitle = {
  '/': 'dashboard',
  '/journal': 'journal',
  '/analytics': 'analytics',
  '/market': 'market',
  '/forum': 'forum',
  '/links': 'links'
}
</script>
