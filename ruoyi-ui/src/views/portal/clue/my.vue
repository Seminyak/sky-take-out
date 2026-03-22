<template>
  <portal-layout active-menu="clue">
    <div class="my-clue-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1>我的线索</h1>
      <p>查看您上报的所有线索及处理进度</p>
    </div>

    <!-- 筛选条件 -->
    <el-card class="filter-card">
      <el-form :model="queryParams" :inline="true">
        <el-form-item label="处理状态">
          <el-select v-model="queryParams.processStatus" placeholder="全部状态" clearable>
            <el-option label="待处理" value="0" />
            <el-option label="处理中" value="1" />
            <el-option label="已处理" value="2" />
            <el-option label="已关闭" value="3" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
          <el-button type="success" icon="el-icon-plus" @click="goToSubmit">上报线索</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 线索列表 -->
    <el-card class="clue-list-card" v-loading="loading">
      <el-table :data="clueList" style="width: 100%">
        <el-table-column label="线索编号" prop="clueNo" width="150" />
        <el-table-column label="线索标题" prop="title" show-overflow-tooltip />
        <el-table-column label="分类" prop="categoryName" width="120" />
        <el-table-column label="紧急程度" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.priorityLevel === '1'" type="danger">紧急</el-tag>
            <el-tag v-else-if="scope.row.priorityLevel === '2'" type="warning">一般</el-tag>
            <el-tag v-else type="info">不紧急</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="处理状态" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.processStatus === '0'" type="info">待处理</el-tag>
            <el-tag v-else-if="scope.row.processStatus === '1'" type="warning">处理中</el-tag>
            <el-tag v-else-if="scope.row.processStatus === '2'" type="success">已处理</el-tag>
            <el-tag v-else type="info">已关闭</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="提交时间" prop="submitTime" width="160" />
        <el-table-column label="操作" fixed="right" width="150">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleView(scope.row)">
              <i class="el-icon-view"></i> 查看
            </el-button>
            <el-button type="text" size="small" @click="handleViewProcess(scope.row)">
              <i class="el-icon-tickets"></i> 进度
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- 线索详情对话框 -->
    <el-dialog title="线索详情" :visible.sync="detailOpen" width="900px" append-to-body>
      <el-descriptions :column="2" border v-if="clueDetail">
        <el-descriptions-item label="线索编号">{{ clueDetail.clueNo }}</el-descriptions-item>
        <el-descriptions-item label="分类">{{ clueDetail.categoryName }}</el-descriptions-item>
        <el-descriptions-item label="紧急程度">
          <el-tag v-if="clueDetail.priorityLevel === '1'" type="danger">紧急</el-tag>
          <el-tag v-else-if="clueDetail.priorityLevel === '2'" type="warning">一般</el-tag>
          <el-tag v-else type="info">不紧急</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="处理状态">
          <el-tag v-if="clueDetail.processStatus === '0'" type="info">待处理</el-tag>
          <el-tag v-else-if="clueDetail.processStatus === '1'" type="warning">处理中</el-tag>
          <el-tag v-else-if="clueDetail.processStatus === '2'" type="success">已处理</el-tag>
          <el-tag v-else type="info">已关闭</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="线索标题" :span="2">{{ clueDetail.title }}</el-descriptions-item>
        <el-descriptions-item label="线索描述" :span="2">{{ clueDetail.description }}</el-descriptions-item>
        <el-descriptions-item label="事发地点">{{ clueDetail.location }}</el-descriptions-item>
        <el-descriptions-item label="发生时间">{{ parseTime(clueDetail.occurTime) }}</el-descriptions-item>
        <el-descriptions-item label="联系方式">{{ clueDetail.contactInfo }}</el-descriptions-item>
        <el-descriptions-item label="提交时间">{{ parseTime(clueDetail.submitTime) }}</el-descriptions-item>
        <el-descriptions-item label="处理人" v-if="clueDetail.assignToName">{{ clueDetail.assignToName }}</el-descriptions-item>
        <el-descriptions-item label="分配时间" v-if="clueDetail.assignTime">{{ parseTime(clueDetail.assignTime) }}</el-descriptions-item>
        <el-descriptions-item label="反馈内容" :span="2" v-if="clueDetail.feedbackContent">
          <div style="white-space: pre-wrap">{{ clueDetail.feedbackContent }}</div>
        </el-descriptions-item>
        <el-descriptions-item label="反馈时间" v-if="clueDetail.feedbackTime">{{ parseTime(clueDetail.feedbackTime) }}</el-descriptions-item>
        <el-descriptions-item label="证据文件" :span="2">
          <div v-if="clueDetail.evidenceFiles && clueDetail.evidenceFiles.trim()">
            <div v-for="(file, index) in getEvidenceFileList(clueDetail.evidenceFiles)" :key="index" style="margin-bottom: 5px;">
              <a :href="file" target="_blank" style="color: #409EFF; text-decoration: none;">
                <i class="el-icon-document"></i> 
                证据文件{{ index + 1 }}
              </a>
              <el-button type="text" size="mini" @click="downloadFile(file)" style="margin-left: 10px;">
                <i class="el-icon-download"></i> 下载
              </el-button>
            </div>
          </div>
          <span v-else style="color: #999;">无</span>
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 处理进度对话框 -->
    <el-dialog title="处理进度" :visible.sync="processOpen" width="900px" append-to-body>
      <el-timeline v-if="processList.length > 0">
        <el-timeline-item
          v-for="(process, index) in processList"
          :key="index"
          :timestamp="parseTime(process.processTime)"
          placement="top"
          :color="getTimelineColor(process.processType)"
        >
          <el-card shadow="hover">
            <div style="margin-bottom: 10px;">
              <el-tag v-if="process.processType === '1'" type="primary" size="medium">
                <i class="el-icon-user-solid"></i> 线索分配
              </el-tag>
              <el-tag v-else-if="process.processType === '2'" type="success" size="medium">
                <i class="el-icon-edit"></i> 线索处理
              </el-tag>
              <el-tag v-else-if="process.processType === '3'" type="warning" size="medium">
                <i class="el-icon-chat-line-round"></i> 线索反馈
              </el-tag>
              <el-tag v-else type="info" size="medium">
                <i class="el-icon-circle-close"></i> 线索关闭
              </el-tag>
              <span style="margin-left: 10px; color: #666; font-size: 14px;">
                <i class="el-icon-user"></i> 处理人：<strong>{{ process.processBy }}</strong>
              </span>
            </div>
            
            <el-descriptions :column="1" border size="small">
              <el-descriptions-item label="处理内容" v-if="process.processContent">
                <div style="white-space: pre-wrap; word-break: break-all;">{{ process.processContent }}</div>
              </el-descriptions-item>
              <el-descriptions-item label="处理结果" v-if="process.processResult">
                <div style="white-space: pre-wrap; word-break: break-all; color: #67C23A; font-weight: bold;">
                  {{ process.processResult }}
                </div>
              </el-descriptions-item>
              <el-descriptions-item label="处理备注" v-if="process.processRemark">
                <div style="white-space: pre-wrap; word-break: break-all; color: #909399;">
                  {{ process.processRemark }}
                </div>
              </el-descriptions-item>
              <el-descriptions-item label="处理附件" v-if="process.processFiles">
                <div v-for="(file, fileIndex) in getProcessFileList(process.processFiles)" :key="fileIndex" style="margin-bottom: 5px;">
                  <a :href="file" target="_blank" style="color: #409EFF; text-decoration: none;">
                    <i class="el-icon-paperclip"></i> 附件{{ fileIndex + 1 }}
                  </a>
                </div>
              </el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-else description="暂无处理记录" :image-size="100"></el-empty>
    </el-dialog>
    </div>
  </portal-layout>
</template>

<script>
import { myClueList, getClueDetail, getClueProcessList } from "@/api/portal/clue";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "MyClue",
  components: {
    PortalLayout
  },
  data() {
    return {
      // 加载状态
      loading: false,
      // 线索列表
      clueList: [],
      // 总数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        processStatus: null
      },
      // 详情对话框
      detailOpen: false,
      clueDetail: null,
      // 进度对话框
      processOpen: false,
      processList: []
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询列表 */
    getList() {
      this.loading = true;
      myClueList(this.queryParams).then(response => {
        this.clueList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    
    /** 搜索 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    
    /** 重置 */
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        processStatus: null
      };
      this.getList();
    },
    
    /** 查看详情 */
    handleView(row) {
      getClueDetail(row.id).then(response => {
        this.clueDetail = response.data;
        this.detailOpen = true;
      });
    },
    
    /** 查看进度 */
    handleViewProcess(row) {
      getClueProcessList(row.id).then(response => {
        this.processList = response.data || [];
        this.processOpen = true;
      });
    },
    
    /** 跳转到上报页面 */
    goToSubmit() {
      this.$router.push('/portal/clue/submit');
    },
    
    /** 获取处理类型名称 */
    getProcessTypeName(type) {
      const typeMap = {
        '1': '线索分配',
        '2': '线索处理',
        '3': '线索反馈',
        '4': '线索关闭'
      };
      return typeMap[type] || '其他操作';
    },
    
    /** 获取证据文件列表 */
    getEvidenceFileList(evidenceFiles) {
      if (!evidenceFiles || !evidenceFiles.trim()) {
        return [];
      }
      return evidenceFiles.split(',').filter(file => file.trim());
    },
    
    /** 下载文件 */
    downloadFile(url) {
      window.open(url, '_blank');
    },
    
    /** 获取时间线颜色 */
    getTimelineColor(processType) {
      const colorMap = {
        '1': '#409EFF', // 分配 - 蓝色
        '2': '#67C23A', // 处理 - 绿色
        '3': '#E6A23C', // 反馈 - 橙色
        '4': '#909399'  // 关闭 - 灰色
      };
      return colorMap[processType] || '#909399';
    },
    
    /** 获取处理附件列表 */
    getProcessFileList(processFiles) {
      if (!processFiles || !processFiles.trim()) {
        return [];
      }
      return processFiles.split(',').filter(file => file.trim());
    }
  }
};
</script>

<style scoped lang="scss">
.my-clue-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: calc(100vh - 84px);
}

.page-header {
  text-align: center;
  margin-bottom: 20px;
  padding: 30px 0;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  
  h1 {
    font-size: 32px;
    color: #333;
    margin: 0 0 10px;
  }
  
  p {
    font-size: 16px;
    color: #666;
    margin: 0;
  }
}

.filter-card,
.clue-list-card {
  margin-bottom: 20px;
}

.process-by {
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}
</style>

