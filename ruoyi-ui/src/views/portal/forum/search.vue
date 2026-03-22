<template>
  <portal-layout active-menu="forum">
    <div class="app-container">
    <el-card shadow="hover">
      <div slot="header" class="clearfix">
        <span style="font-size: 18px; font-weight: bold;">
          <i class="el-icon-search"></i> 搜索结果：{{ keyword }}
        </span>
      </div>

      <!-- 搜索框 -->
      <el-input
        v-model="keyword"
        placeholder="搜索帖子..."
        prefix-icon="el-icon-search"
        clearable
        @keyup.enter.native="handleSearch"
        class="mb20"
      >
        <el-button slot="append" icon="el-icon-search" @click="handleSearch">搜索</el-button>
      </el-input>

      <!-- 搜索结果 -->
      <div v-if="searchResults.length > 0">
        <div
          v-for="post in searchResults"
          :key="post.id"
          class="search-result-item"
          @click="goToPost(post.id)"
        >
          <h3 class="result-title">
            <el-tag v-if="post.isTop === '1'" type="danger" size="small">置顶</el-tag>
            <el-tag v-if="post.isEssence === '1'" type="warning" size="small">精华</el-tag>
            {{ post.title }}
          </h3>
          <p class="result-summary">{{ getPostSummary(post.content) }}</p>
          <div class="result-meta">
            <span class="meta-item">
              <el-tag type="info" size="mini">{{ post.boardName }}</el-tag>
            </span>
            <span class="meta-item">
              <i class="el-icon-user"></i> {{ post.nickName }}
            </span>
            <span class="meta-item">
              <i class="el-icon-time"></i> {{ parseTime(post.createTime, '{y}-{m}-{d}') }}
            </span>
            <span class="meta-item">
              <i class="el-icon-view"></i> {{ post.viewCount || 0 }}
            </span>
            <span class="meta-item">
              <i class="el-icon-star-off"></i> {{ post.likeCount || 0 }}
            </span>
            <span class="meta-item">
              <i class="el-icon-chat-dot-round"></i> {{ post.replyCount || 0 }}
            </span>
          </div>
        </div>

        <pagination
          v-show="total>0"
          :total="total"
          :page.sync="queryParams.pageNum"
          :limit.sync="queryParams.pageSize"
          @pagination="search"
        />
      </div>

      <!-- 无结果 -->
      <div v-else class="no-result">
        <el-empty description="未找到相关帖子"></el-empty>
      </div>
    </el-card>
    </div>
  </portal-layout>
</template>

<script>
import { listPosts } from "@/api/portal/forum";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "ForumSearch",
  components: {
    PortalLayout
  },
  data() {
    return {
      keyword: '',
      searchResults: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: ''
      }
    };
  },
  created() {
    this.keyword = this.$route.query.keyword || '';
    this.queryParams.title = this.keyword;
    if (this.keyword) {
      this.search();
    }
  },
  watch: {
    '$route.query.keyword'(newVal) {
      this.keyword = newVal || '';
      this.queryParams.title = this.keyword;
      this.queryParams.pageNum = 1;
      if (this.keyword) {
        this.search();
      }
    }
  },
  methods: {
    // 搜索
    search() {
      listPosts(this.queryParams).then(response => {
        this.searchResults = response.rows || [];
        this.total = response.total;
      });
    },
    // 执行搜索
    handleSearch() {
      if (this.keyword) {
        this.queryParams.title = this.keyword;
        this.queryParams.pageNum = 1;
        this.search();
        // 更新URL
        this.$router.push({ path: '/portal/forum/search', query: { keyword: this.keyword } });
      }
    },
    // 获取帖子摘要
    getPostSummary(content) {
      if (!content) return '';
      // 移除HTML标签
      const text = content.replace(/<[^>]+>/g, '');
      return text.length > 200 ? text.substring(0, 200) + '...' : text;
    },
    // 跳转到帖子详情
    goToPost(postId) {
      this.$router.push({ path: '/portal/forum/detail', query: { id: postId } });
    }
  }
};
</script>

<style scoped lang="scss">
.mb20 {
  margin-bottom: 20px;
}

.search-result-item {
  padding: 20px;
  border-bottom: 1px solid #EBEEF5;
  cursor: pointer;
  transition: all 0.3s;
  
  &:last-child {
    border-bottom: none;
  }
  
  &:hover {
    background-color: #F5F7FA;
  }
  
  .result-title {
    margin: 0 0 10px 0;
    font-size: 18px;
    color: #303133;
    font-weight: 500;
    
    .el-tag {
      margin-right: 8px;
    }
    
    &:hover {
      color: #409EFF;
    }
  }
  
  .result-summary {
    margin: 10px 0;
    font-size: 14px;
    color: #606266;
    line-height: 1.6;
  }
  
  .result-meta {
    font-size: 13px;
    color: #909399;
    
    .meta-item {
      margin-right: 20px;
      
      i {
        margin-right: 3px;
      }
    }
  }
}

.no-result {
  padding: 60px 0;
}
</style>

