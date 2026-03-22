<template>
  <div class="dashboard-container">
    <!-- 数据统计卡片 -->
    <el-row :gutter="20" class="stat-cards">
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <div class="stat-card stat-card-blue">
          <div class="stat-icon">
            <i class="el-icon-document"></i>
          </div>
          <div class="stat-content">
            <div class="stat-title">反诈知识</div>
            <div class="stat-value">{{ statistics.knowledgeTotal || 0 }}</div>
            <div class="stat-desc">本月新增 {{ statistics.knowledgeMonthAdd || 0 }}</div>
          </div>
        </div>
      </el-col>
      
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <div class="stat-card stat-card-green">
          <div class="stat-icon">
            <i class="el-icon-warning-outline"></i>
          </div>
          <div class="stat-content">
            <div class="stat-title">线索总数</div>
            <div class="stat-value">{{ statistics.clueTotal || 0 }}</div>
            <div class="stat-desc">待处理 {{ statistics.cluePending || 0 }}</div>
          </div>
        </div>
      </el-col>
      
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <div class="stat-card stat-card-orange">
          <div class="stat-icon">
            <i class="el-icon-user"></i>
          </div>
          <div class="stat-content">
            <div class="stat-title">用户总数</div>
            <div class="stat-value">{{ statistics.userTotal || 0 }}</div>
            <div class="stat-desc">社区居民</div>
          </div>
        </div>
      </el-col>
      
      <el-col :xs="12" :sm="12" :md="6" :lg="6">
        <div class="stat-card stat-card-red">
          <div class="stat-icon">
            <i class="el-icon-view"></i>
          </div>
          <div class="stat-content">
            <div class="stat-title">本月访问</div>
            <div class="stat-value">{{ statistics.monthViews || 0 }}</div>
            <div class="stat-desc">今日 {{ statistics.todayViews || 0 }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="chart-row">
      <!-- 知识发布趋势 -->
      <el-col :xs="24" :sm="24" :md="12" :lg="12">
        <el-card class="chart-card">
          <div slot="header">
            <span>近7天知识发布趋势</span>
          </div>
          <div ref="knowledgeTrendChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      
      <!-- 线索上报趋势 -->
      <el-col :xs="24" :sm="24" :md="12" :lg="12">
        <el-card class="chart-card">
          <div slot="header">
            <span>近7天线索上报趋势</span>
          </div>
          <div ref="clueTrendChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <!-- 分类知识统计 -->
      <el-col :xs="24" :sm="24" :md="12" :lg="12">
        <el-card class="chart-card">
          <div slot="header">
            <span>各分类知识数量</span>
          </div>
          <div ref="categoryStatsChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      
      <!-- 内容类型分布 -->
      <el-col :xs="24" :sm="24" :md="12" :lg="12">
        <el-card class="chart-card">
          <div slot="header">
            <span>知识内容类型分布</span>
          </div>
          <div ref="contentTypeChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 热门知识排行 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :xs="24" :sm="24" :md="24" :lg="24">
        <el-card class="chart-card">
          <div slot="header">
            <span>热门知识TOP5</span>
          </div>
          <div ref="hotKnowledgeChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getDashboardStatistics } from '@/api/dashboard'
import * as echarts from 'echarts'

export default {
  name: 'Index',
  data() {
    return {
      statistics: {},
      charts: {}
    }
  },
  mounted() {
    this.loadStatistics()
  },
  beforeDestroy() {
    // 销毁图表实例
    Object.values(this.charts).forEach(chart => {
      if (chart) {
        chart.dispose()
      }
    })
  },
  methods: {
    // 加载统计数据
    loadStatistics() {
      getDashboardStatistics().then(response => {
        this.statistics = response.data
        this.$nextTick(() => {
          this.initCharts()
        })
      })
    },
    
    // 初始化所有图表
    initCharts() {
      this.initKnowledgeTrendChart()
      this.initClueTrendChart()
      this.initCategoryStatsChart()
      this.initContentTypeChart()
      this.initHotKnowledgeChart()
    },
    
    // 知识发布趋势图
    initKnowledgeTrendChart() {
      const chart = echarts.init(this.$refs.knowledgeTrendChart)
      const data = this.statistics.knowledgeTrend || []
      
      const option = {
        tooltip: {
          trigger: 'axis'
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: data.map(item => item.date)
        },
        yAxis: {
          type: 'value'
        },
        series: [{
          name: '发布数量',
          type: 'line',
          smooth: true,
          data: data.map(item => item.count),
          areaStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{
              offset: 0,
              color: 'rgba(64, 158, 255, 0.5)'
            }, {
              offset: 1,
              color: 'rgba(64, 158, 255, 0.1)'
            }])
          },
          itemStyle: {
            color: '#409EFF'
          }
        }]
      }
      
      chart.setOption(option)
      this.charts.knowledgeTrend = chart
      window.addEventListener('resize', () => chart.resize())
    },
    
    // 线索上报趋势图
    initClueTrendChart() {
      const chart = echarts.init(this.$refs.clueTrendChart)
      const data = this.statistics.clueTrend || []
      
      const option = {
        tooltip: {
          trigger: 'axis'
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: data.map(item => item.date)
        },
        yAxis: {
          type: 'value'
        },
        series: [{
          name: '上报数量',
          type: 'line',
          smooth: true,
          data: data.map(item => item.count),
          areaStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{
              offset: 0,
              color: 'rgba(103, 194, 58, 0.5)'
            }, {
              offset: 1,
              color: 'rgba(103, 194, 58, 0.1)'
            }])
          },
          itemStyle: {
            color: '#67C23A'
          }
        }]
      }
      
      chart.setOption(option)
      this.charts.clueTrend = chart
      window.addEventListener('resize', () => chart.resize())
    },
    
    // 分类知识统计图
    initCategoryStatsChart() {
      const chart = echarts.init(this.$refs.categoryStatsChart)
      const data = this.statistics.categoryStats || []
      
      const option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'value'
        },
        yAxis: {
          type: 'category',
          data: data.map(item => item.name)
        },
        series: [{
          name: '知识数量',
          type: 'bar',
          data: data.map(item => item.value),
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [{
              offset: 0,
              color: '#409EFF'
            }, {
              offset: 1,
              color: '#67C23A'
            }])
          }
        }]
      }
      
      chart.setOption(option)
      this.charts.categoryStats = chart
      window.addEventListener('resize', () => chart.resize())
    },
    
    // 内容类型分布图
    initContentTypeChart() {
      const chart = echarts.init(this.$refs.contentTypeChart)
      const data = this.statistics.contentTypeStats || []
      
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          right: '10%',
          top: 'center'
        },
        series: [{
          name: '内容类型',
          type: 'pie',
          radius: ['40%', '70%'],
          center: ['40%', '50%'],
          avoidLabelOverlap: false,
          itemStyle: {
            borderRadius: 10,
            borderColor: '#fff',
            borderWidth: 2
          },
          label: {
            show: false,
            position: 'center'
          },
          emphasis: {
            label: {
              show: true,
              fontSize: '20',
              fontWeight: 'bold'
            }
          },
          labelLine: {
            show: false
          },
          data: data,
          color: ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de']
        }]
      }
      
      chart.setOption(option)
      this.charts.contentType = chart
      window.addEventListener('resize', () => chart.resize())
    },
    
    // 热门知识排行图
    initHotKnowledgeChart() {
      const chart = echarts.init(this.$refs.hotKnowledgeChart)
      const data = this.statistics.hotKnowledge || []
      
      const option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: data.map(item => item.name),
          axisLabel: {
            interval: 0,
            rotate: 30,
            formatter: function(value) {
              return value.length > 10 ? value.substr(0, 10) + '...' : value
            }
          }
        },
        yAxis: {
          type: 'value',
          name: '浏览量'
        },
        series: [{
          name: '浏览量',
          type: 'bar',
          data: data.map(item => item.value),
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 1, 0, 0, [{
              offset: 0,
              color: '#E6A23C'
            }, {
              offset: 1,
              color: '#F56C6C'
            }])
          },
          barWidth: '40%'
        }]
      }
      
      chart.setOption(option)
      this.charts.hotKnowledge = chart
      window.addEventListener('resize', () => chart.resize())
    }
  }
}
</script>

<style scoped lang="scss">
.dashboard-container {
  padding: 20px;
  background-color: #f0f2f5;
  
  .stat-cards {
    margin-bottom: 20px;
  }
  
  .stat-card {
    background: white;
    border-radius: 8px;
    padding: 20px;
    display: flex;
    align-items: center;
    box-shadow: 0 2px 12px 0 rgba(0,0,0,.1);
    transition: all 0.3s;
    height: 120px;
    
    &:hover {
      transform: translateY(-5px);
      box-shadow: 0 4px 20px 0 rgba(0,0,0,.15);
    }
    
    .stat-icon {
      font-size: 48px;
      width: 70px;
      height: 70px;
      line-height: 70px;
      text-align: center;
      border-radius: 50%;
      margin-right: 20px;
    }
    
    .stat-content {
      flex: 1;
      
      .stat-title {
        font-size: 14px;
        color: #909399;
        margin-bottom: 10px;
      }
      
      .stat-value {
        font-size: 28px;
        font-weight: bold;
        margin-bottom: 5px;
      }
      
      .stat-desc {
        font-size: 12px;
        color: #C0C4CC;
      }
    }
    
    &.stat-card-blue {
      .stat-icon {
        background: rgba(64, 158, 255, 0.1);
        color: #409EFF;
      }
      .stat-value {
        color: #409EFF;
      }
    }
    
    &.stat-card-green {
      .stat-icon {
        background: rgba(103, 194, 58, 0.1);
        color: #67C23A;
      }
      .stat-value {
        color: #67C23A;
      }
    }
    
    &.stat-card-orange {
      .stat-icon {
        background: rgba(230, 162, 60, 0.1);
        color: #E6A23C;
      }
      .stat-value {
        color: #E6A23C;
      }
    }
    
    &.stat-card-red {
      .stat-icon {
        background: rgba(245, 108, 108, 0.1);
        color: #F56C6C;
      }
      .stat-value {
        color: #F56C6C;
      }
    }
  }
  
  .chart-row {
    margin-bottom: 20px;
  }
  
  .chart-card {
    box-shadow: 0 2px 12px 0 rgba(0,0,0,.1);
    
    ::v-deep .el-card__header {
      background-color: #fafafa;
      border-bottom: 1px solid #ebeef5;
      padding: 15px 20px;
      
      span {
        font-size: 16px;
        font-weight: 500;
        color: #303133;
      }
    }
  }
}
</style>
