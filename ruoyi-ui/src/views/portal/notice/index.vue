<template>
  <portal-layout active-menu="notice">
    <div class="app-container">
    <el-card shadow="hover">
      <div slot="header" class="clearfix">
        <span style="font-size: 18px; font-weight: bold;">
          <i class="el-icon-bell"></i> 社区公告
        </span>
      </div>

      <!-- 置顶公告 -->
      <div v-if="topNotices.length > 0" class="top-notice-section">
        <h3><i class="el-icon-top"></i> 置顶公告</h3>
        <div
          v-for="notice in topNotices"
          :key="'top-' + notice.id"
          class="notice-item top-notice"
          @click="goToDetail(notice.id)"
        >
          <el-tag type="danger" size="small">置顶</el-tag>
          <el-tag :type="getNoticeTypeTag(notice.noticeType)" size="small">
            {{ getNoticeTypeText(notice.noticeType) }}
          </el-tag>
          <span class="notice-title">{{ notice.title }}</span>
          <span class="notice-meta">
            <i class="el-icon-time"></i> {{ parseTime(notice.publishTime, '{y}-{m}-{d}') }}
            <i class="el-icon-view" style="margin-left: 15px;"></i> {{ notice.viewCount || 0 }}
          </span>
        </div>
        <el-divider></el-divider>
      </div>

      <!-- 普通公告列表 -->
      <div
        v-for="notice in noticeList"
        :key="notice.id"
        class="notice-item"
        @click="goToDetail(notice.id)"
      >
        <el-tag :type="getNoticeTypeTag(notice.noticeType)" size="small">
          {{ getNoticeTypeText(notice.noticeType) }}
        </el-tag>
        <span class="notice-title">{{ notice.title }}</span>
        <span class="notice-meta">
          <i class="el-icon-time"></i> {{ parseTime(notice.publishTime, '{y}-{m}-{d}') }}
          <i class="el-icon-view" style="margin-left: 15px;"></i> {{ notice.viewCount || 0 }}
        </span>
      </div>

      <div v-if="noticeList.length === 0 && topNotices.length === 0" class="no-data">
        <el-empty description="暂无公告"></el-empty>
      </div>

      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="loadNotices"
      />
    </el-card>
    </div>
  </portal-layout>
</template>

<script>
import { listNotices, getTopNotices } from "@/api/portal/notice";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "NoticeIndex",
  components: {
    PortalLayout
  },
  data() {
    return {
      topNotices: [],
      noticeList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10
      }
    };
  },
  created() {
    this.loadTopNotices();
    this.loadNotices();
  },
  methods: {
    // 加载置顶公告
    loadTopNotices() {
      getTopNotices().then(response => {
        this.topNotices = response.data || [];
      });
    },
    // 加载公告列表
    loadNotices() {
      listNotices(this.queryParams).then(response => {
        this.noticeList = response.rows || [];
        this.total = response.total;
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
    // 跳转到详情
    goToDetail(id) {
      this.$router.push({ path: '/portal/notice/detail', query: { id } });
    }
  }
};
</script>

<style scoped lang="scss">
.top-notice-section {
  margin-bottom: 20px;
  
  h3 {
    margin: 0 0 15px 0;
    font-size: 16px;
    color: #303133;
    
    i {
      color: #F56C6C;
    }
  }
}

.notice-item {
  display: flex;
  align-items: center;
  padding: 15px 10px;
  border-bottom: 1px solid #EBEEF5;
  cursor: pointer;
  transition: all 0.3s;
  
  &:last-child {
    border-bottom: none;
  }
  
  &:hover {
    background-color: #F5F7FA;
  }
  
  &.top-notice {
    background-color: #FEF0F0;
    border-radius: 4px;
    margin-bottom: 10px;
    border-bottom: none;
    
    &:hover {
      background-color: #FDE2E2;
    }
  }
  
  .el-tag {
    margin-right: 10px;
    flex-shrink: 0;
  }
  
  .notice-title {
    flex: 1;
    font-size: 15px;
    color: #303133;
    font-weight: 500;
  }
  
  .notice-meta {
    font-size: 13px;
    color: #909399;
    flex-shrink: 0;
    
    i {
      margin-right: 5px;
    }
  }
}

.no-data {
  padding: 40px 0;
}
</style>
