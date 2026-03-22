<template>
  <div class="portal-container">
    <!-- 顶部导航栏 -->
    <portal-header active-menu="home" />

    <!-- 主要内容区域 -->
    <div class="portal-main">
      <!-- 轮播图 -->
      <div class="banner-section">
        <el-carousel height="400px">
          <el-carousel-item v-for="(item, index) in banners" :key="index">
            <div class="banner-item" :style="{ backgroundImage: `url(${item.image})` }">
              <div class="banner-content">
                <h2>{{ item.title }}</h2>
                <p>{{ item.description }}</p>
              </div>
            </div>
          </el-carousel-item>
        </el-carousel>
      </div>

      <!-- 功能模块 -->
      <div class="features-section">
        <div class="container">
          <h2 class="section-title">平台功能</h2>
          <el-row :gutter="20">
            <el-col :xs="24" :sm="12" :md="6" v-for="feature in features" :key="feature.id">
              <div class="feature-card" @click="navigateTo(feature.path)">
                <i :class="feature.icon" class="feature-icon"></i>
                <h3>{{ feature.title }}</h3>
                <p>{{ feature.description }}</p>
              </div>
            </el-col>
          </el-row>
        </div>
      </div>

      <!-- 最新知识 -->
      <div class="knowledge-section">
        <div class="container">
          <h2 class="section-title">
            最新反诈知识
            <el-button type="text" @click="navigateTo('/portal/knowledge')" style="float: right;">查看更多 <i class="el-icon-arrow-right"></i></el-button>
          </h2>
          <el-row :gutter="20">
            <el-col :xs="24" :sm="12" :md="6" v-for="item in knowledgeList" :key="item.id">
              <el-card :body-style="{ padding: '0px' }" shadow="hover" class="knowledge-card">
                <img :src="item.coverImage || defaultCover" class="knowledge-cover">
                <div style="padding: 14px;">
                  <h4 class="knowledge-title">{{ item.title }}</h4>
                  <div class="knowledge-footer">
                    <span class="knowledge-meta"><i class="el-icon-view"></i> {{ item.viewCount }}</span>
                    <span class="knowledge-meta"><i class="el-icon-star-off"></i> {{ item.collectCount }}</span>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>
        </div>
      </div>

      <!-- 最新公告 -->
      <div class="notice-section">
        <div class="container">
          <h2 class="section-title">
            最新公告
            <el-button type="text" @click="navigateTo('/portal/notice')" style="float: right;">查看更多 <i class="el-icon-arrow-right"></i></el-button>
          </h2>
          <el-timeline>
            <el-timeline-item v-for="notice in noticeList" :key="notice.id" :timestamp="notice.createTime" placement="top">
              <el-card>
                <h4>{{ notice.title }}</h4>
                <p>{{ notice.content }}</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
        </div>
      </div>
    </div>

    <!-- 页脚 -->
    <portal-footer />
  </div>
</template>

<script>
import { listPublishedKnowledge } from '@/api/portal/knowledge'
import PortalHeader from '@/components/PortalHeader'
import PortalFooter from '@/components/PortalFooter'

export default {
  name: 'PortalIndex',
  components: {
    PortalHeader,
    PortalFooter
  },
  data() {
    return {
      banners: [
        {
          title: '防范网络诈骗，保护财产安全',
          description: '学习反诈知识，提高防范意识',
          image: require('@/assets/images/login-background.jpg')
        },
        {
          title: '发现诈骗线索，及时上报',
          description: '共建安全社区，人人有责',
          image: require('@/assets/images/login-background.jpg')
        }
      ],
      features: [
        {
          id: 1,
          title: '反诈知识',
          description: '学习各类反诈知识，提高防范意识',
          icon: 'el-icon-reading',
          path: '/portal/knowledge'
        },
        {
          id: 2,
          title: '线索上报',
          description: '发现诈骗线索，及时上报处理',
          icon: 'el-icon-edit-outline',
          path: '/portal/clue/submit'
        },
        {
          id: 3,
          title: '社区论坛',
          description: '参与社区讨论，分享防骗经验',
          icon: 'el-icon-chat-line-round',
          path: '/portal/forum'
        },
        {
          id: 4,
          title: '社区公告',
          description: '查看最新的社区公告和通知',
          icon: 'el-icon-bell',
          path: '/portal/notice'
        }
      ],
      knowledgeList: [],
      noticeList: [],
      defaultCover: require('@/assets/images/profile.jpg')
    }
  },
  created() {
    this.loadKnowledgeList()
    this.loadNoticeList()
  },
  methods: {
    navigateTo(path) {
      this.$router.push(path)
    },
    loadKnowledgeList() {
      // 加载最新知识列表（前4条）
      listPublishedKnowledge({
        pageNum: 1,
        pageSize: 4
      }).then(response => {
        this.knowledgeList = response.rows || []
      }).catch(() => {
        this.knowledgeList = []
      })
    },
    loadNoticeList() {
      // 加载最新公告（前3条）
      // TODO: 调用公告API
      this.noticeList = [
        {
          id: 1,
          title: '欢迎使用社区反诈平台',
          content: '本平台致力于提供反诈知识普及和线索上报服务',
          createTime: '2025-10-28 10:00:00'
        }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
.portal-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f5f5;
}

.portal-main {
  flex: 1;
}

.banner-section {
  margin-bottom: 40px;

  .banner-item {
    height: 400px;
    background-size: cover;
    background-position: center;
    display: flex;
    align-items: center;
    justify-content: center;
    position: relative;

    &::before {
      content: '';
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 0;
      background-color: rgba(0, 0, 0, 0.3);
    }

    .banner-content {
      position: relative;
      color: #fff;
      text-align: center;
      z-index: 1;

      h2 {
        font-size: 48px;
        margin-bottom: 20px;
      }

      p {
        font-size: 24px;
      }
    }
  }
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.section-title {
  font-size: 28px;
  margin-bottom: 30px;
  color: #333;
  border-left: 4px solid #409EFF;
  padding-left: 15px;
}

.features-section {
  padding: 60px 0;
  background-color: #fff;

  .feature-card {
    text-align: center;
    padding: 40px 20px;
    border-radius: 8px;
    transition: all 0.3s;
    cursor: pointer;
    background-color: #f9f9f9;

    &:hover {
      transform: translateY(-10px);
      box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
      background-color: #409EFF;
      color: #fff;

      .feature-icon {
        color: #fff;
      }
    }

    .feature-icon {
      font-size: 48px;
      color: #409EFF;
      margin-bottom: 20px;
      transition: all 0.3s;
    }

    h3 {
      font-size: 20px;
      margin-bottom: 10px;
    }

    p {
      font-size: 14px;
      color: #666;
    }
  }
}

.knowledge-section {
  padding: 60px 0;

  .knowledge-card {
    margin-bottom: 20px;
    cursor: pointer;
    transition: all 0.3s;

    &:hover {
      transform: translateY(-5px);
    }

    .knowledge-cover {
      width: 100%;
      height: 180px;
      object-fit: cover;
    }

    .knowledge-title {
      font-size: 16px;
      margin-bottom: 10px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }

    .knowledge-footer {
      display: flex;
      justify-content: space-between;
      color: #999;
      font-size: 14px;

      .knowledge-meta {
        i {
          margin-right: 5px;
        }
      }
    }
  }
}

.notice-section {
  padding: 60px 0;
  background-color: #fff;

  ::v-deep .el-timeline-item__timestamp {
    color: #999;
  }
}
</style>

