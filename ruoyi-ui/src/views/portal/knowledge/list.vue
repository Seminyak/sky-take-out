<template>
  <portal-layout active-menu="knowledge">
    <div class="knowledge-list-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1>反诈知识库</h1>
      <p>学习反诈知识，提高防范意识</p>
    </div>

    <!-- 搜索和筛选 -->
    <div class="filter-section">
      <el-row :gutter="20">
        <el-col :span="8">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索知识标题"
            prefix-icon="el-icon-search"
            clearable
            @keyup.enter.native="handleSearch"
          >
            <el-button slot="append" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          </el-input>
        </el-col>
        <el-col :span="6">
          <el-select v-model="queryParams.categoryId" placeholder="选择分类" clearable @change="handleQuery">
            <el-option label="全部分类" :value="null"></el-option>
            <el-option
              v-for="category in categoryList"
              :key="category.id"
              :label="category.categoryName"
              :value="category.id"
            />
          </el-select>
        </el-col>
        <el-col :span="6">
          <el-select v-model="queryParams.contentType" placeholder="内容类型" clearable @change="handleQuery">
            <el-option label="全部类型" :value="null"></el-option>
            <el-option label="文章" value="1"></el-option>
            <el-option label="图片" value="2"></el-option>
            <el-option label="视频" value="3"></el-option>
            <el-option label="案例" value="4"></el-option>
          </el-select>
        </el-col>
        <el-col :span="4">
          <el-button type="primary" @click="resetQuery">重置</el-button>
        </el-col>
      </el-row>
    </div>

    <!-- 知识列表 -->
    <div class="knowledge-list" v-loading="loading">
      <el-row :gutter="20" v-if="knowledgeList.length > 0">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="item in knowledgeList" :key="item.id">
          <el-card :body-style="{ padding: '0px' }" shadow="hover" class="knowledge-card" @click.native="viewDetail(item.id)">
            <!-- 封面图 -->
            <img :src="item.coverImage || defaultCover" class="knowledge-cover">
            
            <!-- 标签 -->
            <div class="knowledge-tags" v-if="item.isTop === '1' || item.isRecommend === '1'">
              <el-tag type="danger" size="mini" v-if="item.isTop === '1'">置顶</el-tag>
              <el-tag type="warning" size="mini" v-if="item.isRecommend === '1'">推荐</el-tag>
            </div>

            <!-- 内容 -->
            <div class="knowledge-content">
              <h3 class="knowledge-title">{{ item.title }}</h3>
              <div class="knowledge-meta">
                <span><i class="el-icon-folder"></i> {{ item.categoryName }}</span>
                <span><i class="el-icon-document"></i> {{ getContentTypeLabel(item.contentType) }}</span>
              </div>
              <div class="knowledge-stats">
                <span><i class="el-icon-view"></i> {{ item.viewCount }}</span>
                <span><i class="el-icon-star-off"></i> {{ item.collectCount }}</span>
                <span><i class="el-icon-chat-dot-round"></i> 0</span>
              </div>
              <div class="knowledge-author">
                <span>{{ item.author || '佚名' }}</span>
                <span>{{ parseTime(item.publishTime, '{y}-{m}-{d}') }}</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 空状态 -->
      <el-empty v-else description="暂无知识内容" :image-size="200"></el-empty>
    </div>

    <!-- 分页 -->
    <div class="pagination-container" v-if="total > 0">
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="queryParams.pageNum"
        :page-sizes="[12, 24, 36, 48]"
        :page-size="queryParams.pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total">
      </el-pagination>
    </div>
    </div>
  </portal-layout>
</template>

<script>
import { listPublishedKnowledge } from '@/api/portal/knowledge'
import { listCategory } from '@/api/portal/category'
import PortalLayout from '@/components/PortalLayout'

export default {
  name: 'PortalKnowledgeList',
  components: {
    PortalLayout
  },
  data() {
    return {
      loading: false,
      knowledgeList: [],
      categoryList: [],
      total: 0,
      searchKeyword: '',
      queryParams: {
        pageNum: 1,
        pageSize: 12,
        categoryId: null,
        contentType: null,
        title: null
      },
      defaultCover: require('@/assets/images/profile.jpg')
    }
  },
  created() {
    this.getCategoryList()
    this.getList()
  },
  methods: {
    /** 查询分类列表 */
    getCategoryList() {
      listCategory().then(response => {
        this.categoryList = response.data || []
      })
    },
    /** 查询知识列表 */
    getList() {
      this.loading = true
      listPublishedKnowledge(this.queryParams).then(response => {
        this.knowledgeList = response.rows || []
        this.total = response.total
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    /** 搜索 */
    handleSearch() {
      this.queryParams.title = this.searchKeyword
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 查询 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置 */
    resetQuery() {
      this.searchKeyword = ''
      this.queryParams = {
        pageNum: 1,
        pageSize: 12,
        categoryId: null,
        contentType: null,
        title: null
      }
      this.getList()
    },
    /** 分页大小改变 */
    handleSizeChange(val) {
      this.queryParams.pageSize = val
      this.getList()
    },
    /** 当前页改变 */
    handleCurrentChange(val) {
      this.queryParams.pageNum = val
      this.getList()
    },
    /** 查看详情 */
    viewDetail(id) {
      this.$router.push({
        path: '/portal/knowledge/detail',
        query: { id }
      })
    },
    /** 获取内容类型标签 */
    getContentTypeLabel(value) {
      const typeMap = {
        '1': '文章',
        '2': '图片',
        '3': '视频',
        '4': '案例'
      }
      return typeMap[value] || '未知'
    }
  }
}
</script>

<style lang="scss" scoped>
.knowledge-list-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  text-align: center;
  margin-bottom: 40px;
  
  h1 {
    font-size: 36px;
    color: #333;
    margin-bottom: 10px;
  }
  
  p {
    font-size: 16px;
    color: #666;
  }
}

.filter-section {
  background-color: #fff;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 30px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  
  .el-select,
  .el-input {
    width: 100%;
  }
}

.knowledge-list {
  min-height: 400px;
}

.knowledge-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: all 0.3s;
  position: relative;
  overflow: hidden;

  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
  }

  .knowledge-cover {
    width: 100%;
    height: 180px;
    object-fit: cover;
  }

  .knowledge-tags {
    position: absolute;
    top: 10px;
    right: 10px;
    
    .el-tag {
      margin-left: 5px;
    }
  }

  .knowledge-content {
    padding: 15px;

    .knowledge-title {
      font-size: 16px;
      margin-bottom: 10px;
      overflow: hidden;
      text-overflow: ellipsis;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      height: 44px;
      line-height: 22px;
    }

    .knowledge-meta {
      display: flex;
      gap: 15px;
      font-size: 12px;
      color: #999;
      margin-bottom: 10px;

      span {
        i {
          margin-right: 4px;
        }
      }
    }

    .knowledge-stats {
      display: flex;
      gap: 15px;
      font-size: 13px;
      color: #666;
      margin-bottom: 10px;

      span {
        i {
          margin-right: 4px;
        }
      }
    }

    .knowledge-author {
      display: flex;
      justify-content: space-between;
      font-size: 12px;
      color: #999;
      border-top: 1px solid #f0f0f0;
      padding-top: 10px;
    }
  }
}

.pagination-container {
  margin-top: 30px;
  text-align: center;
}
</style>

