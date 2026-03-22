<template>
  <portal-layout active-menu="forum">
    <div class="app-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="mb20">
      <el-breadcrumb-item :to="{ path: '/portal/forum' }">论坛首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/portal/forum/board', query: { id: postInfo.boardId } }">
        {{ postInfo.boardName }}
      </el-breadcrumb-item>
      <el-breadcrumb-item>{{ postInfo.title }}</el-breadcrumb-item>
    </el-breadcrumb>

    <!-- 帖子内容 -->
    <el-card shadow="hover" class="mb20" v-loading="loading">
      <div class="post-header">
        <div>
          <h2 class="post-title">
            <el-tag v-if="postInfo.isTop === '1'" type="danger" size="small">置顶</el-tag>
            <el-tag v-if="postInfo.isEssence === '1'" type="warning" size="small">精华</el-tag>
            {{ postInfo.title }}
          </h2>
          <div class="post-meta">
            <span><i class="el-icon-user"></i> {{ postInfo.nickName }}</span>
            <span><i class="el-icon-time"></i> {{ parseTime(postInfo.createTime) }}</span>
            <span><i class="el-icon-view"></i> 浏览 {{ postInfo.viewCount || 0 }}</span>
            <span><i class="el-icon-star-off"></i> 点赞 {{ postInfo.likeCount || 0 }}</span>
            <span><i class="el-icon-chat-dot-round"></i> 回复 {{ postInfo.replyCount || 0 }}</span>
          </div>
        </div>
        <el-button
          type="primary"
          :icon="liked ? 'el-icon-star-on' : 'el-icon-star-off'"
          @click="handleLike"
          :loading="liking"
        >
          {{ liked ? '已点赞' : '点赞' }}
        </el-button>
      </div>

      <el-divider></el-divider>

      <!-- 帖子富文本内容 -->
      <div class="post-content" v-html="postInfo.content"></div>

      <!-- 帖子图片 -->
      <div class="post-images" v-if="postInfo.images">
        <el-image
          v-for="(img, index) in postInfo.images.split(',')"
          :key="index"
          :src="img"
          :preview-src-list="postInfo.images.split(',')"
          fit="cover"
          style="width: 200px; height: 200px; margin: 5px; border-radius: 4px;"
        ></el-image>
      </div>
    </el-card>

    <!-- 回复列表 -->
    <el-card shadow="hover" class="mb20">
      <div slot="header" class="clearfix">
        <span style="font-size: 16px; font-weight: bold;">
          <i class="el-icon-chat-dot-round"></i> 全部回复 ({{ replyList.length }})
        </span>
      </div>

      <div v-if="replyList.length === 0" class="no-reply">
        <el-empty description="暂无回复，快来抢沙发吧~"></el-empty>
      </div>

      <div v-else>
        <div v-for="reply in replyList" :key="reply.id" class="reply-item">
          <div class="reply-header">
            <div class="reply-user">
              <el-avatar :size="40" icon="el-icon-user-solid"></el-avatar>
              <div class="reply-info">
                <div class="reply-name">{{ reply.nickName }}</div>
                <div class="reply-time">{{ parseTime(reply.createTime) }}</div>
              </div>
            </div>
            <el-button
              type="text"
              :icon="reply.liked ? 'el-icon-star-on' : 'el-icon-star-off'"
              @click="handleLikeReply(reply)"
            >
              {{ reply.likeCount || 0 }}
            </el-button>
          </div>

          <!-- 回复富文本内容 -->
          <div class="reply-content" v-html="reply.content"></div>

          <!-- 回复图片 -->
          <div class="reply-images" v-if="reply.images">
            <el-image
              v-for="(img, index) in reply.images.split(',')"
              :key="index"
              :src="img"
              :preview-src-list="reply.images.split(',')"
              fit="cover"
              style="width: 150px; height: 150px; margin: 5px; border-radius: 4px;"
            ></el-image>
          </div>

          <el-divider v-if="reply !== replyList[replyList.length - 1]"></el-divider>
        </div>
      </div>
    </el-card>

    <!-- 发表回复 -->
    <el-card shadow="hover">
      <div slot="header" class="clearfix">
        <span style="font-size: 16px; font-weight: bold;">
          <i class="el-icon-edit"></i> 发表回复
        </span>
      </div>

      <el-form ref="replyForm" :model="replyForm" :rules="replyRules">
        <el-form-item prop="content">
          <editor v-model="replyForm.content" :min-height="200"/>
        </el-form-item>
        <el-form-item>
          <image-upload v-model="replyForm.images" :limit="9"/>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitReply" :loading="replying">发表回复</el-button>
          <el-button @click="resetReplyForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    </div>
  </portal-layout>
</template>

<script>
import { getPostDetail, likePost, listReplies, publishReply, likeReply } from "@/api/portal/forum";
import Editor from "@/components/Editor";
import ImageUpload from "@/components/ImageUpload";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "ForumDetail",
  components: {
    PortalLayout,
    Editor,
    ImageUpload
  },
  data() {
    return {
      postId: null,
      postInfo: {},
      replyList: [],
      loading: false,
      liked: false,
      liking: false,
      replying: false,
      replyForm: {
        postId: null,
        content: '',
        images: ''
      },
      replyRules: {
        content: [
          { required: true, message: "请输入回复内容", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.postId = this.$route.query.id;
    if (this.postId) {
      this.loadPostDetail();
      this.loadReplies();
    }
  },
  methods: {
    // 加载帖子详情
    loadPostDetail() {
      this.loading = true;
      getPostDetail(this.postId).then(response => {
        this.postInfo = response.data;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    // 加载回复列表
    loadReplies() {
      listReplies(this.postId).then(response => {
        this.replyList = response.data || [];
      });
    },
    // 点赞帖子
    handleLike() {
      this.liking = true;
      likePost(this.postId).then(response => {
        this.$modal.msgSuccess("点赞成功");
        this.liked = true;
        this.postInfo.likeCount = (this.postInfo.likeCount || 0) + 1;
        this.liking = false;
      }).catch(() => {
        this.liking = false;
      });
    },
    // 点赞回复
    handleLikeReply(reply) {
      likeReply(reply.id).then(response => {
        this.$modal.msgSuccess("点赞成功");
        reply.liked = true;
        reply.likeCount = (reply.likeCount || 0) + 1;
      });
    },
    // 提交回复
    submitReply() {
      this.$refs.replyForm.validate(valid => {
        if (valid) {
          this.replying = true;
          this.replyForm.postId = this.postId;
          publishReply(this.replyForm).then(response => {
            this.$modal.msgSuccess("回复成功");
            this.resetReplyForm();
            this.loadReplies();
            this.postInfo.replyCount = (this.postInfo.replyCount || 0) + 1;
            this.replying = false;
          }).catch(() => {
            this.replying = false;
          });
        }
      });
    },
    // 重置回复表单
    resetReplyForm() {
      this.replyForm = {
        postId: this.postId,
        content: '',
        images: ''
      };
      this.$refs.replyForm.clearValidate();
    }
  }
};
</script>

<style scoped lang="scss">
.mb20 {
  margin-bottom: 20px;
}

.post-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  
  .post-title {
    margin: 0 0 15px 0;
    font-size: 24px;
    color: #303133;
    
    .el-tag {
      margin-right: 10px;
    }
  }
  
  .post-meta {
    color: #909399;
    font-size: 14px;
    
    span {
      margin-right: 20px;
      
      i {
        margin-right: 5px;
      }
    }
  }
}

.post-content {
  font-size: 15px;
  line-height: 1.8;
  color: #606266;
  margin: 20px 0;
  
  ::v-deep img {
    max-width: 100%;
    border-radius: 4px;
  }
}

.post-images {
  margin-top: 20px;
}

.reply-item {
  margin-bottom: 20px;
  
  .reply-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 15px;
    
    .reply-user {
      display: flex;
      align-items: center;
      
      .reply-info {
        margin-left: 12px;
        
        .reply-name {
          font-size: 15px;
          font-weight: 500;
          color: #303133;
          margin-bottom: 5px;
        }
        
        .reply-time {
          font-size: 13px;
          color: #909399;
        }
      }
    }
  }
  
  .reply-content {
    font-size: 14px;
    line-height: 1.6;
    color: #606266;
    margin-left: 52px;
    
    ::v-deep img {
      max-width: 100%;
      border-radius: 4px;
    }
  }
  
  .reply-images {
    margin-left: 52px;
    margin-top: 10px;
  }
}

.no-reply {
  padding: 40px 0;
}
</style>
