<template>
  <portal-layout active-menu="notice">
    <div class="app-container">
    <el-card shadow="hover" v-loading="loading">
      <div class="notice-header">
        <h2 class="notice-title">{{ noticeInfo.title }}</h2>
        <div class="notice-meta">
          <el-tag :type="getNoticeTypeTag(noticeInfo.noticeType)" size="small">
            {{ getNoticeTypeText(noticeInfo.noticeType) }}
          </el-tag>
          <span v-if="noticeInfo.isTop === '1'">
            <el-tag type="danger" size="small">置顶</el-tag>
          </span>
          <span class="meta-item">
            <i class="el-icon-time"></i> {{ parseTime(noticeInfo.publishTime) }}
          </span>
          <span class="meta-item">
            <i class="el-icon-view"></i> 浏览 {{ noticeInfo.viewCount || 0 }}
          </span>
        </div>
      </div>

      <el-divider></el-divider>

      <!-- 公告富文本内容 -->
      <div class="notice-content" v-html="noticeInfo.content"></div>

      <el-divider></el-divider>

      <div class="notice-footer">
        <el-button @click="goBack">返回列表</el-button>
      </div>
    </el-card>
    </div>
  </portal-layout>
</template>

<script>
import { getNoticeDetail } from "@/api/portal/notice";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "NoticeDetail",
  components: {
    PortalLayout
  },
  data() {
    return {
      noticeId: null,
      noticeInfo: {},
      loading: false
    };
  },
  created() {
    this.noticeId = this.$route.query.id;
    if (this.noticeId) {
      this.loadNoticeDetail();
    }
  },
  methods: {
    // 加载公告详情
    loadNoticeDetail() {
      this.loading = true;
      getNoticeDetail(this.noticeId).then(response => {
        this.noticeInfo = response.data;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },
    // 获取公告类型标签颜色
    getNoticeTypeTag(type) {
      const typeMap = {
        '1': '',
        '2': 'success',
        '3': 'danger'
      };
      return typeMap[type] || '';
    },
    // 获取公告类型文本
    getNoticeTypeText(type) {
      const typeMap = {
        '1': '系统公告',
        '2': '活动公告',
        '3': '紧急通知'
      };
      return typeMap[type] || '公告';
    },
    // 返回列表
    goBack() {
      this.$router.push({ path: '/portal/notice' });
    }
  }
};
</script>

<style scoped lang="scss">
.notice-header {
  .notice-title {
    margin: 0 0 20px 0;
    font-size: 28px;
    color: #303133;
    font-weight: bold;
    line-height: 1.4;
  }
  
  .notice-meta {
    display: flex;
    align-items: center;
    flex-wrap: wrap;
    gap: 10px;
    
    .meta-item {
      font-size: 14px;
      color: #909399;
      
      i {
        margin-right: 5px;
      }
    }
  }
}

.notice-content {
  font-size: 16px;
  line-height: 1.8;
  color: #606266;
  min-height: 200px;
  
  ::v-deep {
    img {
      max-width: 100%;
      border-radius: 4px;
      margin: 10px 0;
    }
    
    p {
      margin: 15px 0;
    }
    
    h1, h2, h3, h4, h5, h6 {
      margin: 20px 0 15px 0;
      font-weight: 600;
    }
    
    ul, ol {
      padding-left: 25px;
      margin: 15px 0;
    }
    
    blockquote {
      border-left: 4px solid #409EFF;
      padding-left: 15px;
      margin: 15px 0;
      color: #606266;
      background-color: #F5F7FA;
      padding: 10px 15px;
      border-radius: 4px;
    }
  }
}

.notice-footer {
  text-align: center;
  margin-top: 20px;
}
</style>
