<template>
  <div>
    <!-- KPI Cards -->
    <div class="kpi">
      <div class="app-card kpi-item">
        <div class="kpi-title">净值</div>
        <div class="kpi-value">112,384</div>
      </div>
      <div class="app-card kpi-item">
        <div class="kpi-title">胜率</div>
        <div class="kpi-value">58.3%</div>
      </div>
      <div class="app-card kpi-item">
        <div class="kpi-title">盈亏比（PF）</div>
        <div class="kpi-value">1.72</div>
      </div>
      <div class="app-card kpi-item">
        <div class="kpi-title">最大回撤</div>
        <div class="kpi-value">-8.4%</div>
      </div>
    </div>

    <!-- Chart -->
    <div class="app-card page-section" style="padding:16px">
      <div style="font-weight:700;margin-bottom:12px">资金曲线</div>
      <div id="equity-chart" style="width:100%;height:360px"></div>
    </div>
  </div>
</template>

<script setup>
import * as echarts from 'echarts'
import { onMounted } from 'vue'

onMounted(() => {
  const el = document.getElementById('equity-chart')
  const chart = echarts.init(el)
  chart.setOption({
    tooltip: {trigger: 'axis'},
    grid: {left: 40, right: 20, top: 20, bottom: 30},
    xAxis: {type: 'category', boundaryGap: false, data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']},
    yAxis: {type: 'value'},
    series: [
      {type: 'line', smooth: true, areaStyle: {}, data: [100, 108, 102, 115, 128, 130, 140]}
    ]
  })
})
</script>
