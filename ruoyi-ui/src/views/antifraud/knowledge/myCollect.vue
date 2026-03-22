<template>
  <div class="app-container">
    <el-row :gutter="20" class="collect-list">
      <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="item in collectList" :key="item.id">
        <el-card class="collect-card" shadow="hover">
          <div class="collect-item">
            <div class="knowledge-title" @click="viewKnowledge(item.knowledgeId)">
              {{ item.knowledgeTitle }}
            </div>
            <div class="knowledge-category">
              <el-tag size="mini" type="info">{{ item.categoryName }}</el-tag>
            </div>
            <div class="collect-time">
              收藏于 {{ parseTime(item.createTime, '{y}-{m}-{d}') }}
            </div>
            <div class="collect-actions">
              <el-button type="text" size="small" @click="viewKnowledge(item.knowledgeId)">
                查看
              </el-button>
              <el-button type="text" size="small" style="color: #f56c6c" @click="handleUncollect(item)">
                取消收藏
              </el-button>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 分页 -->
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
import { myCollectList, uncollectKnowledge } from '@/api/antifraud/knowledge/collect'

export default {
  name: 'MyCollect',
  data() {
    return {
      collectList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 12
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      myCollectList(this.queryParams).then(response => {
        this.collectList = response.rows
        this.total = response.total
      })
    },
    viewKnowledge(knowledgeId) {
      // TODO: 跳转到知识详情页
      this.$message.info('跳转到知识详情：' + knowledgeId)
    },
    handleUncollect(item) {
      this.$modal.confirm('确定取消收藏该知识吗？').then(() => {
        return uncollectKnowledge(item.knowledgeId)
      }).then(() => {
        this.$modal.msgSuccess('取消收藏成功')
        this.getList()
      })
    }
  }
}
</script>

<style scoped lang="scss">
.collect-list {
  min-height: 400px;
}

.collect-card {
  margin-bottom: 20px;
  cursor: pointer;
  
  &:hover {
    .knowledge-title {
      color: #409EFF;
    }
  }
}

.collect-item {
  .knowledge-title {
    font-size: 16px;
    font-weight: 500;
    margin-bottom: 12px;
    overflow: hidden;
    text-overflow: ellipsis;
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
    cursor: pointer;
    transition: color 0.3s;
  }
  
  .knowledge-category {
    margin-bottom: 12px;
  }
  
  .collect-time {
    font-size: 12px;
    color: #909399;
    margin-bottom: 12px;
  }
  
  .collect-actions {
    border-top: 1px solid #f0f0f0;
    padding-top: 12px;
    display: flex;
    justify-content: space-between;
  }
}
</style>

