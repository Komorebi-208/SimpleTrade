<template>
  <el-container style="height:100vh">
    <el-aside width="220px" class="app-card" style="margin:16px">
      <Sidebar :active="$route.path" />
    </el-aside>

    <el-container>
      <el-header class="app-card" style="margin:16px">
        <HeaderBar />
      </el-header>

      <el-main style="padding:0 16px 16px 16px">
        <div style="padding:16px">
          <router-view />
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import Sidebar from './components/Sidebar.vue'
import HeaderBar from './components/HeaderBar.vue'
</script>
