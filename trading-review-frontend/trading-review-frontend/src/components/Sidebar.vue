<template>
  <div>
    <div style="padding:20px 16px;font-weight:800;font-size:18px">Trading Review</div>
    <el-menu
        :default-active="active"
        router
        background-color="transparent"
        class="el-menu-vertical-demo"
    >
      <el-menu-item index="/"><i class="el-icon-data-line" /> 仪表盘</el-menu-item>
      <el-menu-item index="/journal"><i class="el-icon-notebook-1" /> 交易簿</el-menu-item>
      <el-menu-item index="/analytics"><i class="el-icon-pie-chart" /> 分析</el-menu-item>
      <el-menu-item index="/market"><i class="el-icon-trend-charts" /> 行情</el-menu-item>
      <el-menu-item index="/forum"><i class="el-icon-chat-dot-round" /> 论坛</el-menu-item>
      <el-menu-item index="/links"><i class="el-icon-link" /> 资源链接</el-menu-item>
    </el-menu>
  </div>
</template>

<script setup>
defineProps({ active: String })
</script>

<style scoped>
.el-menu { border-right: none; }
.el-menu-item.is-active { background: rgba(59,130,246,.12); border-radius: 8px; }
.el-menu-item { margin: 4px 8px; }
</style>
