<template>
  <div class="knowledge-comment">
    <!-- 评论输入框 -->
    <div class="comment-input-box">
      <el-input
        v-model="commentContent"
        type="textarea"
        :rows="3"
        placeholder="请输入评论内容..."
        maxlength="500"
        show-word-limit
      />
      <el-button
        type="primary"
        size="small"
        style="margin-top: 10px"
        @click="submitComment"
        :disabled="!commentContent.trim()"
      >
        发表评论
      </el-button>
    </div>

    <!-- 评论列表 -->
    <div class="comment-list">
      <div class="comment-title">
        评论列表 ({{ total }})
      </div>
      
      <el-empty v-if="commentList.length === 0" description="暂无评论"></el-empty>
      
      <div v-else>
        <div
          v-for="comment in commentList"
          :key="comment.id"
          class="comment-item"
        >
          <!-- 评论头部 -->
          <div class="comment-header">
            <el-avatar :src="comment.avatar || defaultAvatar" :size="40"></el-avatar>
            <div class="comment-info">
              <div class="comment-user">{{ comment.nickName }}</div>
              <div class="comment-time">{{ parseTime(comment.createTime) }}</div>
            </div>
          </div>

          <!-- 评论内容 -->
          <div class="comment-content">{{ comment.content }}</div>

          <!-- 评论操作 -->
          <div class="comment-actions">
            <span class="action-item" @click="handleLike(comment)">
              <i :class="comment.liked ? 'el-icon-star-on' : 'el-icon-star-off'"></i>
              点赞 ({{ comment.likeCount }})
            </span>
            <span class="action-item" @click="handleReply(comment)">
              <i class="el-icon-chat-line-round"></i>
              回复
            </span>
          </div>

          <!-- 回复输入框 -->
          <div v-if="replyCommentId === comment.id" class="reply-input-box">
            <el-input
              v-model="replyContent"
              type="textarea"
              :rows="2"
              :placeholder="`回复 @${comment.nickName}`"
              maxlength="500"
            />
            <div class="reply-actions">
              <el-button size="mini" @click="cancelReply">取消</el-button>
              <el-button type="primary" size="mini" @click="submitReply(comment)">
                回复
              </el-button>
            </div>
          </div>

          <!-- 子评论列表 -->
          <div v-if="comment.children && comment.children.length > 0" class="child-comments">
            <div
              v-for="child in comment.children"
              :key="child.id"
              class="child-comment-item"
            >
              <div class="comment-header">
                <el-avatar :src="child.avatar || defaultAvatar" :size="32"></el-avatar>
                <div class="comment-info">
                  <div class="comment-user">
                    {{ child.nickName }}
                    <span v-if="child.parentNickName" class="reply-to">
                      回复 @{{ child.parentNickName }}
                    </span>
                  </div>
                  <div class="comment-time">{{ parseTime(child.createTime) }}</div>
                </div>
              </div>
              <div class="comment-content">{{ child.content }}</div>
              <div class="comment-actions">
                <span class="action-item" @click="handleLike(child)">
                  <i :class="child.liked ? 'el-icon-star-on' : 'el-icon-star-off'"></i>
                  点赞 ({{ child.likeCount }})
                </span>
                <span class="action-item" @click="handleReply(child)">
                  <i class="el-icon-chat-line-round"></i>
                  回复
                </span>
              </div>
              
              <!-- 子评论回复框 -->
              <div v-if="replyCommentId === child.id" class="reply-input-box">
                <el-input
                  v-model="replyContent"
                  type="textarea"
                  :rows="2"
                  :placeholder="`回复 @${child.nickName}`"
                  maxlength="500"
                />
                <div class="reply-actions">
                  <el-button size="mini" @click="cancelReply">取消</el-button>
                  <el-button type="primary" size="mini" @click="submitReply(child)">
                    回复
                  </el-button>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { getCommentTree, publishComment, likeComment, unlikeComment } from '@/api/antifraud/knowledge/comment'

export default {
  name: 'KnowledgeComment',
  props: {
    knowledgeId: {
      type: Number,
      required: true
    }
  },
  data() {
    return {
      commentContent: '',
      replyContent: '',
      replyCommentId: null,
      commentList: [],
      total: 0,
      defaultAvatar: require('@/assets/images/profile.jpg')
    }
  },
  mounted() {
    this.loadComments()
  },
  methods: {
    // 加载评论列表
    loadComments() {
      getCommentTree(this.knowledgeId).then(response => {
        this.commentList = response.data
        this.total = this.countComments(this.commentList)
      })
    },
    
    // 统计评论总数（包括子评论）
    countComments(comments) {
      let count = comments.length
      comments.forEach(comment => {
        if (comment.children && comment.children.length > 0) {
          count += this.countComments(comment.children)
        }
      })
      return count
    },
    
    // 发表评论
    submitComment() {
      if (!this.commentContent.trim()) {
        return
      }
      
      const data = {
        knowledgeId: this.knowledgeId,
        content: this.commentContent.trim(),
        parentId: 0
      }
      
      publishComment(data).then(() => {
        this.$message.success('评论成功')
        this.commentContent = ''
        this.loadComments()
      })
    },
    
    // 点击回复
    handleReply(comment) {
      this.replyCommentId = comment.id
      this.replyContent = ''
    },
    
    // 取消回复
    cancelReply() {
      this.replyCommentId = null
      this.replyContent = ''
    },
    
    // 提交回复
    submitReply(comment) {
      if (!this.replyContent.trim()) {
        return
      }
      
      const data = {
        knowledgeId: this.knowledgeId,
        content: this.replyContent.trim(),
        parentId: comment.parentId === 0 ? comment.id : comment.parentId
      }
      
      publishComment(data).then(() => {
        this.$message.success('回复成功')
        this.cancelReply()
        this.loadComments()
      })
    },
    
    // 点赞/取消点赞
    handleLike(comment) {
      if (comment.liked) {
        unlikeComment(comment.id).then(() => {
          comment.liked = false
          comment.likeCount--
        })
      } else {
        likeComment(comment.id).then(() => {
          comment.liked = true
          comment.likeCount++
        })
      }
    }
  }
}
</script>

<style scoped lang="scss">
.knowledge-comment {
  margin-top: 30px;
  
  .comment-input-box {
    padding: 20px;
    background: #f5f7fa;
    border-radius: 4px;
    margin-bottom: 20px;
  }
  
  .comment-title {
    font-size: 16px;
    font-weight: 500;
    margin-bottom: 20px;
    padding-bottom: 10px;
    border-bottom: 1px solid #eee;
  }
  
  .comment-item {
    padding: 20px 0;
    border-bottom: 1px solid #f0f0f0;
    
    &:last-child {
      border-bottom: none;
    }
  }
  
  .comment-header {
    display: flex;
    align-items: center;
    margin-bottom: 12px;
    
    .comment-info {
      margin-left: 12px;
      flex: 1;
      
      .comment-user {
        font-weight: 500;
        color: #303133;
        
        .reply-to {
          color: #909399;
          font-size: 13px;
          margin-left: 5px;
        }
      }
      
      .comment-time {
        font-size: 12px;
        color: #909399;
        margin-top: 4px;
      }
    }
  }
  
  .comment-content {
    padding-left: 52px;
    color: #606266;
    line-height: 1.6;
    margin-bottom: 12px;
  }
  
  .comment-actions {
    padding-left: 52px;
    display: flex;
    gap: 20px;
    
    .action-item {
      font-size: 13px;
      color: #909399;
      cursor: pointer;
      
      &:hover {
        color: #409EFF;
      }
      
      i {
        margin-right: 4px;
      }
    }
  }
  
  .reply-input-box {
    margin-top: 12px;
    padding-left: 52px;
    
    .reply-actions {
      margin-top: 8px;
      text-align: right;
    }
  }
  
  .child-comments {
    margin-top: 16px;
    padding-left: 52px;
    
    .child-comment-item {
      padding: 12px 0;
      border-top: 1px dashed #f0f0f0;
      
      &:first-child {
        border-top: none;
      }
    }
  }
}
</style>

