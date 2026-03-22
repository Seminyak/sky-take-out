<template>
  <portal-layout active-menu="forum">
    <div class="app-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="mb20">
      <el-breadcrumb-item :to="{ path: '/portal/forum' }">论坛首页</el-breadcrumb-item>
      <el-breadcrumb-item>{{ boardInfo.boardName }}</el-breadcrumb-item>
    </el-breadcrumb>

    <!-- 板块信息 -->
    <el-card shadow="hover" class="mb20">
      <div class="board-header">
        <div class="board-title">
          <i :class="boardInfo.icon || 'el-icon-chat-dot-round'" style="font-size: 36px; color: #409EFF; margin-right: 15px;"></i>
          <div>
            <h2>{{ boardInfo.boardName }}</h2>
            <p class="board-description">{{ boardInfo.description }}</p>
          </div>
        </div>
        <el-button type="primary" icon="el-icon-edit" @click="openPublishDialog">发表帖子</el-button>
      </div>
    </el-card>

    <!-- 帖子列表 -->
    <el-card shadow="hover">
      <el-table :data="postList" style="width: 100%" @row-click="goToPost" v-loading="loading">
        <el-table-column label="标题" min-width="350">
          <template slot-scope="scope">
            <div class="post-title">
              <el-tag v-if="scope.row.isTop === '1'" type="danger" size="small">置顶</el-tag>
              <el-tag v-if="scope.row.isEssence === '1'" type="warning" size="small">精华</el-tag>
              <span class="title-text">{{ scope.row.title }}</span>
            </div>
            <div class="post-summary">{{ getPostSummary(scope.row.content) }}</div>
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

      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="loadPosts"
      />
    </el-card>

    <!-- 发帖对话框 -->
    <el-dialog title="发表帖子" :visible.sync="publishDialog" width="70%" :close-on-click-modal="false">
      <el-form ref="postForm" :model="postForm" :rules="postRules" label-width="80px">
        <el-form-item label="帖子标题" prop="title">
          <el-input v-model="postForm.title" placeholder="请输入帖子标题" maxlength="100" show-word-limit />
        </el-form-item>
        <el-form-item label="帖子内容" prop="content">
          <editor v-model="postForm.content" :min-height="300"/>
        </el-form-item>
        <el-form-item label="上传图片">
          <image-upload v-model="postForm.images" :limit="9"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="publishDialog = false">取 消</el-button>
        <el-button type="primary" @click="submitPost" :loading="submitting">发 布</el-button>
      </div>
    </el-dialog>
    </div>
  </portal-layout>
</template>

<script>
import { getBoardDetail, listPosts, publishPost } from "@/api/portal/forum";
import Editor from "@/components/Editor";
import ImageUpload from "@/components/ImageUpload";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "ForumBoard",
  components: {
    PortalLayout,
    Editor,
    ImageUpload
  },
  data() {
    return {
      boardId: null,
      boardInfo: {},
      postList: [],
      total: 0,
      loading: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        boardId: null
      },
      publishDialog: false,
      submitting: false,
      postForm: {
        title: '',
        content: '',
        images: '',
        boardId: null
      },
      postRules: {
        title: [
          { required: true, message: "请输入帖子标题", trigger: "blur" },
          { min: 5, max: 100, message: "标题长度在 5 到 100 个字符", trigger: "blur" }
        ],
        content: [
          { required: true, message: "请输入帖子内容", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.boardId = this.$route.query.id;
    if (this.boardId) {
      this.queryParams.boardId = this.boardId;
      this.loadBoardInfo();
      this.loadPosts();
    }
  },
  methods: {
    // 加载板块信息
    loadBoardInfo() {
      getBoardDetail(this.boardId).then(response => {
        this.boardInfo = response.data;
      });
    },
    // 加载帖子列表
    loadPosts() {
      this.loading = true;
      listPosts(this.queryParams).then(response => {
        this.postList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 获取帖子摘要
    getPostSummary(content) {
      if (!content) return '';
      // 移除HTML标签
      const text = content.replace(/<[^>]+>/g, '');
      return text.length > 100 ? text.substring(0, 100) + '...' : text;
    },
    // 跳转到帖子详情
    goToPost(row) {
      this.$router.push({ path: '/portal/forum/detail', query: { id: row.id } });
    },
    // 打开发帖对话框
    openPublishDialog() {
      this.postForm = {
        title: '',
        content: '',
        images: '',
        boardId: this.boardId
      };
      this.publishDialog = true;
      this.$nextTick(() => {
        this.$refs.postForm.clearValidate();
      });
    },
    // 提交帖子
    submitPost() {
      this.$refs.postForm.validate(valid => {
        if (valid) {
          this.submitting = true;
          publishPost(this.postForm).then(response => {
            this.$modal.msgSuccess("发布成功");
            this.publishDialog = false;
            this.loadPosts();
            this.submitting = false;
          }).catch(() => {
            this.submitting = false;
          });
        }
      });
    }
  }
};
</script>

<style scoped lang="scss">
.mb20 {
  margin-bottom: 20px;
}

.board-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  
  .board-title {
    display: flex;
    align-items: center;
    
    h2 {
      margin: 0 0 10px 0;
      font-size: 24px;
      color: #303133;
    }
    
    .board-description {
      margin: 0;
      font-size: 14px;
      color: #909399;
    }
  }
}

.post-title {
  margin-bottom: 8px;
  
  .el-tag {
    margin-right: 8px;
  }
  
  .title-text {
    font-size: 15px;
    font-weight: 500;
    color: #303133;
    cursor: pointer;
    
    &:hover {
      color: #409EFF;
    }
  }
}

.post-summary {
  font-size: 13px;
  color: #909399;
  margin-top: 5px;
  line-height: 1.5;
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
