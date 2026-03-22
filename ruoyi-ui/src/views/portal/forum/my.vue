<template>
  <portal-layout active-menu="forum">
    <div class="app-container">
    <el-card shadow="hover">
      <div slot="header" class="clearfix">
        <span style="font-size: 18px; font-weight: bold;">
          <i class="el-icon-document"></i> 我的帖子
        </span>
      </div>

      <el-table :data="postList" style="width: 100%" v-loading="loading">
        <el-table-column label="标题" min-width="300">
          <template slot-scope="scope">
            <div class="post-title">
              <el-tag v-if="scope.row.isTop === '1'" type="danger" size="small">置顶</el-tag>
              <el-tag v-if="scope.row.isEssence === '1'" type="warning" size="small">精华</el-tag>
              <span class="title-text" @click="goToPost(scope.row.id)">{{ scope.row.title }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="板块" align="center" width="120">
          <template slot-scope="scope">
            <el-tag type="info" size="small">{{ scope.row.boardName }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.status === '0'" type="warning" size="small">待审核</el-tag>
            <el-tag v-else-if="scope.row.status === '1'" type="success" size="small">已发布</el-tag>
            <el-tag v-else type="info" size="small">已隐藏</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="统计" align="center" width="180">
          <template slot-scope="scope">
            <span class="stats-item">
              <i class="el-icon-view"></i> {{ scope.row.viewCount || 0 }}
            </span>
            <span class="stats-item">
              <i class="el-icon-star-off"></i> {{ scope.row.likeCount || 0 }}
            </span>
            <span class="stats-item">
              <i class="el-icon-chat-dot-round"></i> {{ scope.row.replyCount || 0 }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="发布时间" align="center" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.createTime) }}</span>
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="loadMyPosts"
      />
    </el-card>
    </div>
  </portal-layout>
</template>

<script>
import { getMyPosts } from "@/api/portal/forum";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "MyPosts",
  components: {
    PortalLayout
  },
  data() {
    return {
      postList: [],
      total: 0,
      loading: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10
      }
    };
  },
  created() {
    this.loadMyPosts();
  },
  methods: {
    // 加载我的帖子
    loadMyPosts() {
      this.loading = true;
      getMyPosts(this.queryParams).then(response => {
        this.postList = response.rows;
        this.total = response.total;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    // 跳转到帖子详情
    goToPost(postId) {
      this.$router.push({ path: '/portal/forum/detail', query: { id: postId } });
    }
  }
};
</script>

<style scoped lang="scss">
.post-title {
  .el-tag {
    margin-right: 8px;
  }
  
  .title-text {
    font-size: 15px;
    color: #303133;
    cursor: pointer;
    
    &:hover {
      color: #409EFF;
    }
  }
}

.stats-item {
  margin-right: 15px;
  color: #909399;
  font-size: 13px;
  
  i {
    margin-right: 3px;
  }
}
</style>

