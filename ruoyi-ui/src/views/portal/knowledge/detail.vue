<template>
  <portal-layout active-menu="knowledge">
    <div class="knowledge-detail-container" v-loading="loading">
      <div class="container" v-if="knowledge">
      <!-- 返回按钮 -->
      <el-button icon="el-icon-back" @click="goBack" class="back-btn">返回列表</el-button>

      <!-- 文章头部 -->
      <div class="article-header">
        <h1 class="article-title">{{ knowledge.title }}</h1>
        <div class="article-tags" v-if="knowledge.isTop === '1' || knowledge.isRecommend === '1'">
          <el-tag type="danger" v-if="knowledge.isTop === '1'">置顶</el-tag>
          <el-tag type="warning" v-if="knowledge.isRecommend === '1'">推荐</el-tag>
        </div>
        <div class="article-meta">
          <span><i class="el-icon-user"></i> {{ knowledge.author || '佚名' }}</span>
          <span><i class="el-icon-time"></i> {{ parseTime(knowledge.publishTime) }}</span>
          <span><i class="el-icon-folder"></i> {{ knowledge.categoryName }}</span>
          <span><i class="el-icon-view"></i> {{ knowledge.viewCount }} 阅读</span>
        </div>
      </div>

      <!-- 文章内容 -->
      <div class="article-content">
        <!-- 封面图 -->
        <div class="article-cover" v-if="knowledge.coverImage">
          <img :src="knowledge.coverImage" alt="封面图">
        </div>

        <!-- 文章内容 -->
        <div class="article-body" v-if="knowledge.contentType === '1'">
          <div v-html="knowledge.content"></div>
        </div>

        <!-- 图片内容 -->
        <div class="article-image" v-if="knowledge.contentType === '2' && knowledge.mediaUrl">
          <img :src="knowledge.mediaUrl" alt="图片内容">
        </div>

        <!-- 视频内容 -->
        <div class="article-video" v-if="knowledge.contentType === '3' && knowledge.mediaUrl">
          <video :src="knowledge.mediaUrl" controls width="100%"></video>
        </div>

        <!-- 案例内容 -->
        <div class="article-case" v-if="knowledge.contentType === '4'">
          <div v-html="knowledge.content"></div>
        </div>
      </div>

      <!-- 标签 -->
      <div class="article-tags-section" v-if="knowledge.tags">
        <label>标签：</label>
        <el-tag
          v-for="(tag, index) in knowledge.tags.split(',')"
          :key="index"
          size="medium"
          style="margin-right: 10px;"
        >
          {{ tag.trim() }}
        </el-tag>
      </div>

      <!-- 来源 -->
      <div class="article-source" v-if="knowledge.source">
        <span>来源：{{ knowledge.source }}</span>
      </div>

      <!-- 互动按钮 -->
      <div class="article-actions">
        <el-button icon="el-icon-star-off" @click="handleCollect" :type="isCollected ? 'warning' : ''">
          {{ isCollected ? '已收藏' : '收藏' }}（{{ knowledge.collectCount }}）
        </el-button>
        <el-button icon="el-icon-share" @click="handleShare">分享（{{ knowledge.shareCount }}）</el-button>
      </div>

      <!-- 评论区 -->
      <div class="comment-section">
        <h3>评论区（{{ commentList.length }}）</h3>
        
        <!-- 发表评论 -->
        <div class="comment-form">
          <el-input
            type="textarea"
            v-model="commentForm.content"
            placeholder="请输入评论内容..."
            :rows="3"
            maxlength="500"
            show-word-limit
          ></el-input>
          <el-button type="primary" size="small" @click="handlePublishComment" style="margin-top: 10px;">
            <i class="el-icon-s-promotion"></i> 发表评论
          </el-button>
        </div>
        
        <!-- 评论列表 -->
        <div class="comment-list" v-if="commentList.length > 0">
          <div class="comment-item" v-for="comment in commentList" :key="comment.id">
            <!-- 评论头部 -->
            <div class="comment-header">
              <el-avatar :src="comment.avatar" size="small">{{ comment.nickName ? comment.nickName.charAt(0) : 'U' }}</el-avatar>
              <span class="comment-user">{{ comment.nickName || '匿名用户' }}</span>
              <span class="comment-time">{{ parseTime(comment.createTime) }}</span>
            </div>
            
            <!-- 评论内容 -->
            <div class="comment-content">{{ comment.content }}</div>
            
            <!-- 评论操作 -->
            <div class="comment-actions">
              <el-button type="text" size="small" @click="handleLikeComment(comment)">
                <i class="el-icon-thumb"></i> 点赞 {{ comment.likeCount > 0 ? `(${comment.likeCount})` : '' }}
              </el-button>
              <el-button type="text" size="small" @click="handleReply(comment)">
                <i class="el-icon-chat-dot-round"></i> 回复
              </el-button>
            </div>
            
            <!-- 回复框 -->
            <div class="reply-form" v-if="replyForm.show && replyForm.parentId === comment.id">
              <el-input
                type="textarea"
                v-model="replyForm.content"
                :placeholder="'回复 ' + replyForm.parentNickName + '...'"
                :rows="2"
                maxlength="500"
                show-word-limit
              ></el-input>
              <div style="margin-top: 10px;">
                <el-button type="primary" size="small" @click="handlePublishReply">发表回复</el-button>
                <el-button size="small" @click="replyForm.show = false">取消</el-button>
              </div>
            </div>
            
            <!-- 子评论列表 -->
            <div class="reply-list" v-if="comment.children && comment.children.length > 0">
              <div class="reply-item" v-for="reply in comment.children" :key="reply.id">
                <div class="reply-header">
                  <el-avatar :src="reply.avatar" size="small">{{ reply.nickName ? reply.nickName.charAt(0) : 'U' }}</el-avatar>
                  <span class="reply-user">{{ reply.nickName || '匿名用户' }}</span>
                  <span v-if="reply.parentNickName" class="reply-to">回复 {{ reply.parentNickName }}</span>
                  <span class="reply-time">{{ parseTime(reply.createTime) }}</span>
                </div>
                <div class="reply-content">{{ reply.content }}</div>
                <div class="reply-actions">
                  <el-button type="text" size="small" @click="handleLikeComment(reply)">
                    <i class="el-icon-thumb"></i> {{ reply.likeCount > 0 ? reply.likeCount : '' }}
                  </el-button>
                  <el-button type="text" size="small" @click="handleReply(reply)">
                    <i class="el-icon-chat-dot-round"></i> 回复
                  </el-button>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 空状态 -->
        <el-empty v-else description="暂无评论，快来发表第一条评论吧！" :image-size="100"></el-empty>
      </div>

      <!-- 相关推荐 -->
      <div class="recommend-section">
        <h3>相关推荐</h3>
        <el-row :gutter="20">
          <el-col :span="6" v-for="item in recommendList" :key="item.id">
            <el-card :body-style="{ padding: '0px' }" shadow="hover" class="recommend-card" @click.native="viewDetail(item.id)">
              <img :src="item.coverImage || defaultCover" class="recommend-cover">
              <div class="recommend-content">
                <h4>{{ item.title }}</h4>
                <div class="recommend-meta">
                  <span><i class="el-icon-view"></i> {{ item.viewCount }}</span>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </div>

    <!-- 空状态 -->
    <el-empty v-else description="知识不存在或已下架" :image-size="200"></el-empty>
    </div>
  </portal-layout>
</template>

<script>
import { getKnowledge, getRecommendKnowledge } from '@/api/portal/knowledge'
import { collectKnowledge, uncollectKnowledge, isCollected } from '@/api/portal/collect'
import { getCommentTree, publishComment, likeComment } from '@/api/portal/comment'
import PortalLayout from '@/components/PortalLayout'

export default {
  name: 'PortalKnowledgeDetail',
  components: {
    PortalLayout
  },
  data() {
    return {
      loading: false,
      knowledge: null,
      recommendList: [],
      isCollected: false,
      defaultCover: require('@/assets/images/profile.jpg'),
      // 评论相关
      commentList: [],
      commentForm: {
        knowledgeId: null,
        parentId: 0,
        content: ''
      },
      replyForm: {
        show: false,
        parentId: null,
        parentNickName: '',
        content: ''
      }
    }
  },
  created() {
    const id = this.$route.query.id
    if (id) {
      this.commentForm.knowledgeId = id
      this.getDetail(id)
      this.getRecommend()
      this.checkCollected(id)
      this.getComments(id)
    }
  },
  methods: {
    /** 获取详情 */
    getDetail(id) {
      this.loading = true
      getKnowledge(id).then(response => {
        this.knowledge = response.data
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    /** 获取推荐 */
    getRecommend() {
      getRecommendKnowledge(4).then(response => {
        this.recommendList = response.data || []
      })
    },
    /** 检查是否已收藏 */
    checkCollected(id) {
      isCollected(id).then(response => {
        this.isCollected = response.data
      })
    },
    /** 获取评论列表 */
    getComments(id) {
      getCommentTree(id).then(response => {
        this.commentList = response.data || []
      })
    },
    /** 返回 */
    goBack() {
      this.$router.back()
    },
    /** 收藏/取消收藏 */
    handleCollect() {
      if (this.isCollected) {
        // 取消收藏
        uncollectKnowledge(this.knowledge.id).then(() => {
          this.$message.success('取消收藏成功')
          this.isCollected = false
          this.knowledge.collectCount--
        })
      } else {
        // 收藏
        collectKnowledge(this.knowledge.id).then(() => {
          this.$message.success('收藏成功')
          this.isCollected = true
          this.knowledge.collectCount++
        })
      }
    },
    /** 分享 */
    handleShare() {
      this.$message.info('分享功能即将上线')
    },
    /** 发表评论 */
    handlePublishComment() {
      if (!this.commentForm.content || this.commentForm.content.trim() === '') {
        this.$message.warning('请输入评论内容')
        return
      }
      
      publishComment(this.commentForm).then(() => {
        this.$message.success('评论发表成功')
        this.commentForm.content = ''
        this.getComments(this.commentForm.knowledgeId)
      })
    },
    /** 点击回复 */
    handleReply(comment) {
      this.replyForm.show = true
      this.replyForm.parentId = comment.id
      this.replyForm.parentNickName = comment.nickName || '匿名用户'
      this.replyForm.content = ''
    },
    /** 发表回复 */
    handlePublishReply() {
      if (!this.replyForm.content || this.replyForm.content.trim() === '') {
        this.$message.warning('请输入回复内容')
        return
      }
      
      const data = {
        knowledgeId: this.commentForm.knowledgeId,
        parentId: this.replyForm.parentId,
        content: this.replyForm.content
      }
      
      publishComment(data).then(() => {
        this.$message.success('回复发表成功')
        this.replyForm.show = false
        this.replyForm.content = ''
        this.getComments(this.commentForm.knowledgeId)
      })
    },
    /** 点赞评论 */
    handleLikeComment(comment) {
      likeComment(comment.id).then(() => {
        this.$message.success('点赞成功')
        comment.likeCount++
      })
    },
    /** 查看推荐详情 */
    viewDetail(id) {
      this.$router.push({
        path: '/portal/knowledge/detail',
        query: { id }
      })
      // 重新加载页面
      this.commentForm.knowledgeId = id
      this.getDetail(id)
      this.getRecommend()
      this.checkCollected(id)
      this.getComments(id)
      // 滚动到顶部
      window.scrollTo(0, 0)
    }
  }
}
</script>

<style lang="scss" scoped>
.knowledge-detail-container {
  background-color: #f5f5f5;
  min-height: 100vh;
  padding: 20px 0;
}

.container {
  max-width: 900px;
  margin: 0 auto;
  background-color: #fff;
  padding: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.back-btn {
  margin-bottom: 20px;
}

.article-header {
  border-bottom: 1px solid #e8e8e8;
  padding-bottom: 20px;
  margin-bottom: 30px;

  .article-title {
    font-size: 32px;
    font-weight: bold;
    color: #333;
    margin-bottom: 10px;
    line-height: 1.4;
  }

  .article-tags {
    margin-bottom: 15px;

    .el-tag {
      margin-right: 10px;
    }
  }

  .article-meta {
    display: flex;
    gap: 30px;
    font-size: 14px;
    color: #999;

    span {
      i {
        margin-right: 5px;
      }
    }
  }
}

.article-content {
  .article-cover {
    margin-bottom: 30px;
    text-align: center;

    img {
      max-width: 100%;
      border-radius: 8px;
    }
  }

  .article-body,
  .article-case {
    font-size: 16px;
    line-height: 1.8;
    color: #333;

    ::v-deep img {
      max-width: 100%;
      height: auto;
    }

    ::v-deep p {
      margin-bottom: 1em;
    }

    ::v-deep h1,
    ::v-deep h2,
    ::v-deep h3,
    ::v-deep h4 {
      margin: 1.5em 0 0.8em;
    }
  }

  .article-image {
    text-align: center;

    img {
      max-width: 100%;
      border-radius: 8px;
    }
  }

  .article-video {
    margin: 30px 0;

    video {
      border-radius: 8px;
    }
  }
}

.article-tags-section {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid #e8e8e8;

  label {
    font-weight: bold;
    margin-right: 10px;
  }
}

.article-source {
  margin-top: 15px;
  font-size: 14px;
  color: #999;
}

.article-actions {
  margin-top: 30px;
  text-align: center;
  padding: 30px 0;
  border-top: 1px solid #e8e8e8;
  border-bottom: 1px solid #e8e8e8;

  .el-button {
    margin: 0 10px;
  }
}

.comment-section {
  margin-top: 40px;
  padding-top: 40px;
  border-top: 1px solid #e8e8e8;

  h3 {
    font-size: 20px;
    margin-bottom: 20px;
    color: #333;
  }

  .comment-form {
    margin-bottom: 30px;
  }

  .comment-list {
    .comment-item {
      margin-bottom: 25px;
      padding-bottom: 25px;
      border-bottom: 1px solid #f0f0f0;

      &:last-child {
        border-bottom: none;
      }

      .comment-header {
        display: flex;
        align-items: center;
        margin-bottom: 10px;

        .comment-user {
          margin-left: 10px;
          font-weight: 500;
          color: #333;
        }

        .comment-time {
          margin-left: auto;
          font-size: 12px;
          color: #999;
        }
      }

      .comment-content {
        margin-left: 42px;
        margin-bottom: 10px;
        line-height: 1.6;
        color: #666;
      }

      .comment-actions {
        margin-left: 42px;
        
        .el-button {
          padding: 0;
          font-size: 12px;
          margin-right: 15px;
        }
      }

      .reply-form {
        margin: 15px 0 0 42px;
        padding: 15px;
        background: #f9f9f9;
        border-radius: 4px;
      }

      .reply-list {
        margin-top: 15px;
        margin-left: 42px;
        padding-left: 20px;
        border-left: 2px solid #f0f0f0;

        .reply-item {
          margin-bottom: 15px;
          padding-bottom: 15px;
          border-bottom: 1px solid #f5f5f5;

          &:last-child {
            border-bottom: none;
          }

          .reply-header {
            display: flex;
            align-items: center;
            margin-bottom: 8px;

            .reply-user {
              margin-left: 8px;
              font-weight: 500;
              font-size: 13px;
              color: #333;
            }

            .reply-to {
              margin-left: 5px;
              font-size: 12px;
              color: #999;

              &::before {
                content: '→ ';
              }
            }

            .reply-time {
              margin-left: auto;
              font-size: 12px;
              color: #999;
            }
          }

          .reply-content {
            margin-left: 38px;
            font-size: 14px;
            line-height: 1.6;
            color: #666;
          }

          .reply-actions {
            margin-left: 38px;
            margin-top: 8px;

            .el-button {
              padding: 0;
              font-size: 12px;
              margin-right: 10px;
            }
          }
        }
      }
    }
  }
}

.recommend-section {
  margin-top: 40px;

  h3 {
    font-size: 20px;
    margin-bottom: 20px;
  }

  .recommend-card {
    cursor: pointer;
    transition: all 0.3s;

    &:hover {
      transform: translateY(-5px);
    }

    .recommend-cover {
      width: 100%;
      height: 120px;
      object-fit: cover;
    }

    .recommend-content {
      padding: 10px;

      h4 {
        font-size: 14px;
        margin-bottom: 8px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }

      .recommend-meta {
        font-size: 12px;
        color: #999;

        span {
          i {
            margin-right: 4px;
          }
        }
      }
    }
  }
}
</style>

