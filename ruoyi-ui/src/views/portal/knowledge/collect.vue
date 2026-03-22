<template>
  <portal-layout active-menu="knowledge">
    <div class="collect-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1>我的收藏</h1>
      <p>您收藏的反诈知识</p>
    </div>

    <!-- 收藏列表 -->
    <div class="collect-list" v-loading="loading">
      <el-row :gutter="20" v-if="collectList.length > 0">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="item in collectList" :key="item.id">
          <el-card :body-style="{ padding: '0px' }" shadow="hover" class="collect-card">
            <!-- 封面图 -->
            <img :src="item.coverImage || defaultCover" class="collect-cover" @click="viewDetail(item.knowledgeId)">
            
            <!-- 内容 -->
            <div class="collect-content">
              <h3 class="collect-title" @click="viewDetail(item.knowledgeId)">{{ item.knowledgeTitle }}</h3>
              <div class="collect-meta">
                <span><i class="el-icon-folder"></i> {{ item.categoryName }}</span>
                <span><i class="el-icon-time"></i> {{ parseTime(item.createTime, '{y}-{m}-{d}') }}</span>
              </div>
              <div class="collect-actions">
                <el-button type="text" size="small" @click="handleUncollect(item)">
                  <i class="el-icon-delete"></i> 取消收藏
                </el-button>
                <el-button type="text" size="small" @click="viewDetail(item.knowledgeId)">
                  <i class="el-icon-view"></i> 查看详情
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 空状态 -->
      <el-empty v-if="collectList.length === 0 && !loading" description="还没有收藏任何知识">
        <el-button type="primary" @click="goToKnowledgeList">去浏览知识</el-button>
      </el-empty>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </div>
    </div>
  </portal-layout>
</template>

<script>
import { getMyCollects, uncollectKnowledge } from "@/api/portal/collect";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "MyCollect",
  components: {
    PortalLayout
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 收藏列表
      collectList: [],
      // 总数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 12
      },
      // 默认封面
      defaultCover: require("@/assets/images/profile.jpg")
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询收藏列表 */
    getList() {
      this.loading = true;
      getMyCollects(this.queryParams).then(response => {
        this.collectList = response.rows;
        this.total = response.total;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    
    /** 取消收藏 */
    handleUncollect(item) {
      this.$confirm('确定要取消收藏"' + item.knowledgeTitle + '"吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        uncollectKnowledge(item.knowledgeId).then(() => {
          this.$message.success('取消收藏成功');
          this.getList();
        });
      }).catch(() => {});
    },
    
    /** 查看详情 */
    viewDetail(knowledgeId) {
      this.$router.push({ 
        path: '/portal/knowledge/detail',
        query: { id: knowledgeId }
      });
    },
    
    /** 去浏览知识 */
    goToKnowledgeList() {
      this.$router.push('/portal/knowledge');
    }
  }
};
</script>

<style scoped lang="scss">
.collect-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: calc(100vh - 84px);
}

.page-header {
  text-align: center;
  margin-bottom: 30px;
  padding: 30px 0;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  
  h1 {
    font-size: 32px;
    color: #333;
    margin: 0 0 10px;
  }
  
  p {
    font-size: 16px;
    color: #666;
    margin: 0;
  }
}

.collect-list {
  .collect-card {
    margin-bottom: 20px;
    cursor: pointer;
    transition: all 0.3s;
    height: 100%;
    
    &:hover {
      transform: translateY(-5px);
      box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
    }
    
    .collect-cover {
      width: 100%;
      height: 180px;
      object-fit: cover;
      display: block;
    }
    
    .collect-content {
      padding: 15px;
      
      .collect-title {
        font-size: 16px;
        color: #333;
        margin: 0 0 10px;
        overflow: hidden;
        text-overflow: ellipsis;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
        line-height: 1.5;
        height: 48px;
        cursor: pointer;
        
        &:hover {
          color: #409EFF;
        }
      }
      
      .collect-meta {
        font-size: 12px;
        color: #999;
        margin-bottom: 10px;
        
        span {
          margin-right: 15px;
          
          i {
            margin-right: 5px;
          }
        }
      }
      
      .collect-actions {
        border-top: 1px solid #f0f0f0;
        padding-top: 10px;
        display: flex;
        justify-content: space-between;
        
        .el-button {
          padding: 0;
          
          i {
            margin-right: 3px;
          }
        }
      }
    }
  }
}
</style>

