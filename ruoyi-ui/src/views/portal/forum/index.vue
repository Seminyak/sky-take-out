<template>
  <portal-layout active-menu="forum">
    <div class="app-container">
    <!-- 搜索区域 -->
    <el-row :gutter="20" class="mb20">
      <el-col :span="24">
        <el-card shadow="hover">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索帖子..."
            prefix-icon="el-icon-search"
            clearable
            @keyup.enter.native="handleSearch"
            style="width: 100%"
          >
            <el-button slot="append" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          </el-input>
        </el-card>
      </el-col>
    </el-row>

    <!-- 板块列表 -->
    <el-row :gutter="20" class="mb20">
      <el-col :span="24">
        <el-card shadow="hover">
          <div slot="header" class="clearfix">
            <span style="font-size: 18px; font-weight: bold;">
              <i class="el-icon-collection"></i> 论坛板块
            </span>
          </div>
          <el-row :gutter="20">
            <el-col
              v-for="board in boardList"
              :key="board.id"
              :xs="24"
              :sm="12"
              :md="8"
              :lg="6"
              class="mb20"
            >
              <el-card shadow="hover" class="board-card" @click.native="goToBoard(board.id)">
                <div class="board-content">
                  <div class="board-icon">
                    <i :class="board.icon || 'el-icon-chat-dot-round'" style="font-size: 40px; color: #409EFF;"></i>
                  </div>
                  <div class="board-info">
                    <h3>{{ board.boardName }}</h3>
                    <p class="board-desc">{{ board.description }}</p>
                    <div class="board-stats">
                      <span><i class="el-icon-document"></i> 帖子: {{ board.postCount || 0 }}</span>
                    </div>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>

    <!-- 热门帖子 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card shadow="hover">
          <div slot="header" class="clearfix">
            <span style="font-size: 18px; font-weight: bold;">
              <i class="el-icon-star-on"></i> 热门帖子
            </span>
          </div>
          <el-table :data="hotPosts" style="width: 100%" @row-click="goToPost">
            <el-table-column label="标题" min-width="300">
              <template slot-scope="scope">
                <div class="post-title">
                  <el-tag v-if="scope.row.isTop === '1'" type="danger" size="small">置顶</el-tag>
                  <el-tag v-if="scope.row.isEssence === '1'" type="warning" size="small">精华</el-tag>
                  <span class="title-text">{{ scope.row.title }}</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="板块" align="center" width="120">
              <template slot-scope="scope">
                <el-tag type="info" size="small">{{ scope.row.boardName }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="发布人" align="center" width="120" prop="nickName" />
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
        </el-card>
      </el-col>
    </el-row>
    </div>
  </portal-layout>
</template>

<script>
import { listBoards, getHotPosts } from "@/api/portal/forum";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "ForumIndex",
  components: {
    PortalLayout
  },
  data() {
    return {
      boardList: [],
      hotPosts: [],
      searchKeyword: ''
    };
  },
  created() {
    this.loadBoards();
    this.loadHotPosts();
  },
  methods: {
    // 加载板块列表
    loadBoards() {
      listBoards({}).then(response => {
        this.boardList = response.data || [];
      });
    },
    // 加载热门帖子
    loadHotPosts() {
      getHotPosts(10).then(response => {
        this.hotPosts = response.data || [];
      });
    },
    // 跳转到板块
    goToBoard(boardId) {
      this.$router.push({ path: '/portal/forum/board', query: { id: boardId } });
    },
    // 跳转到帖子详情
    goToPost(row) {
      this.$router.push({ path: '/portal/forum/detail', query: { id: row.id } });
    },
    // 搜索
    handleSearch() {
      if (this.searchKeyword) {
        this.$router.push({ path: '/portal/forum/search', query: { keyword: this.searchKeyword } });
      }
    }
  }
};
</script>

<style scoped lang="scss">
.mb20 {
  margin-bottom: 20px;
}

.board-card {
  cursor: pointer;
  transition: all 0.3s;
  
  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 4px 12px rgba(0,0,0,0.15);
  }
}

.board-content {
  text-align: center;
  
  .board-icon {
    margin-bottom: 15px;
  }
  
  .board-info {
    h3 {
      margin: 10px 0;
      font-size: 16px;
      color: #303133;
    }
    
    .board-desc {
      font-size: 14px;
      color: #909399;
      margin: 10px 0;
      min-height: 40px;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      overflow: hidden;
    }
    
    .board-stats {
      font-size: 12px;
      color: #606266;
      margin-top: 10px;
      
      span {
        margin-right: 10px;
      }
    }
  }
}

.post-title {
  .el-tag {
    margin-right: 8px;
  }
  
  .title-text {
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

::v-deep .el-table__row {
  cursor: pointer;
  
  &:hover {
    background-color: #f5f7fa;
  }
}
</style>
