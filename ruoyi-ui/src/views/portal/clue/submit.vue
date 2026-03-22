<template>
  <portal-layout active-menu="clue">
    <div class="clue-submit-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1>线索上报</h1>
      <p>发现可疑诈骗行为？立即向我们反映，共建反诈防护网</p>
    </div>

    <!-- 上报表单 -->
    <el-card class="submit-form-card">
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <!-- 基本信息 -->
        <div class="form-section">
          <h3>基本信息</h3>
          
          <el-form-item label="线索分类" prop="categoryId">
            <el-select v-model="form.categoryId" placeholder="请选择线索分类" style="width: 100%">
              <el-option
                v-for="category in categoryList"
                :key="category.id"
                :label="category.categoryName"
                :value="category.id"
              />
            </el-select>
          </el-form-item>

          <el-form-item label="紧急程度" prop="priorityLevel">
            <el-radio-group v-model="form.priorityLevel">
              <el-radio label="1">紧急</el-radio>
              <el-radio label="2">一般</el-radio>
              <el-radio label="3">不紧急</el-radio>
            </el-radio-group>
          </el-form-item>

          <el-form-item label="线索标题" prop="title">
            <el-input v-model="form.title" placeholder="请简要描述线索内容" maxlength="100" show-word-limit />
          </el-form-item>

          <el-form-item label="线索描述" prop="description">
            <el-input
              v-model="form.description"
              type="textarea"
              :rows="6"
              placeholder="请详细描述诈骗线索，包括发生时间、地点、涉及人员、手段方式等"
              maxlength="2000"
              show-word-limit
            />
          </el-form-item>
        </div>

        <!-- 详细信息 -->
        <div class="form-section">
          <h3>详细信息</h3>

          <el-form-item label="事发地点" prop="location">
            <el-input v-model="form.location" placeholder="请输入事发地点" maxlength="200" />
          </el-form-item>

          <el-form-item label="发生时间" prop="occurTime">
            <el-date-picker
              v-model="form.occurTime"
              type="datetime"
              placeholder="选择发生时间"
              style="width: 100%"
              value-format="yyyy-MM-dd HH:mm:ss"
            />
          </el-form-item>

          <el-form-item label="联系方式" prop="contactInfo">
            <el-input v-model="form.contactInfo" placeholder="请输入您的联系方式（手机/邮箱）" maxlength="100" />
            <div class="form-tip">方便我们联系您了解详细情况和反馈处理结果</div>
          </el-form-item>
        </div>

        <!-- 证据上传 -->
        <div class="form-section">
          <h3>证据材料</h3>
          
          <el-form-item label="证据文件">
            <file-upload v-model="form.evidenceFiles" :limit="5" />
            <div class="form-tip">
              可上传截图、录音、视频等证据材料，支持多个文件，单个文件不超过10MB
            </div>
          </el-form-item>
        </div>

        <!-- 匿名选项 -->
        <div class="form-section">
          <h3>隐私设置</h3>
          
          <el-form-item label="匿名上报">
            <el-switch
              v-model="form.isAnonymous"
              active-value="1"
              inactive-value="0"
              active-text="匿名"
              inactive-text="实名"
            />
            <div class="form-tip">
              选择匿名后，您的身份信息将不会显示给其他人
            </div>
          </el-form-item>
        </div>

        <!-- 提交按钮 -->
        <el-form-item>
          <el-button type="primary" size="large" @click="submitForm" :loading="submitting">
            <i class="el-icon-s-promotion"></i> 提交线索
          </el-button>
          <el-button size="large" @click="resetForm">
            <i class="el-icon-refresh-left"></i> 重置
          </el-button>
          <el-button size="large" @click="goToMyClues">
            <i class="el-icon-document"></i> 我的线索
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 温馨提示 -->
    <el-card class="tips-card">
      <div slot="header">
        <i class="el-icon-warning-outline"></i> 温馨提示
      </div>
      <ul class="tips-list">
        <li>请如实填写线索信息，虚假举报将承担法律责任</li>
        <li>我们会对所有线索进行核实，并在3个工作日内给予反馈</li>
        <li>您的个人信息将严格保密，请放心上报</li>
        <li>紧急情况请同时拨打110报警</li>
      </ul>
    </el-card>
    </div>
  </portal-layout>
</template>

<script>
import { submitClue, listClueCategories } from "@/api/portal/clue";
import FileUpload from "@/components/FileUpload";
import PortalLayout from '@/components/PortalLayout'

export default {
  name: "ClueSubmit",
  components: {
    PortalLayout,
    FileUpload
  },
  data() {
    return {
      // 表单数据
      form: {
        categoryId: null,
        title: '',
        description: '',
        evidenceFiles: '',
        contactInfo: '',
        location: '',
        occurTime: null,
        isAnonymous: '0',
        priorityLevel: '2'
      },
      // 分类列表
      categoryList: [],
      // 提交状态
      submitting: false,
      // 表单验证
      rules: {
        categoryId: [
          { required: true, message: "请选择线索分类", trigger: "change" }
        ],
        title: [
          { required: true, message: "请输入线索标题", trigger: "blur" },
          { min: 5, max: 100, message: "标题长度在5到100个字符", trigger: "blur" }
        ],
        description: [
          { required: true, message: "请输入线索描述", trigger: "blur" },
          { min: 10, max: 2000, message: "描述长度在10到2000个字符", trigger: "blur" }
        ],
        contactInfo: [
          { required: true, message: "请输入联系方式", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getCategoryList();
  },
  methods: {
    /** 获取分类列表 */
    getCategoryList() {
      listClueCategories().then(response => {
        this.categoryList = response.data || [];
      });
    },
    
    /** 提交表单 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.submitting = true;
          submitClue(this.form).then(response => {
            this.$modal.msgSuccess(response.msg || "线索上报成功");
            this.resetForm();
            // 询问是否跳转到我的线索
            this.$confirm('是否查看我的线索列表？', '提示', {
              confirmButtonText: '查看',
              cancelButtonText: '继续上报',
              type: 'success'
            }).then(() => {
              this.goToMyClues();
            }).catch(() => {});
          }).finally(() => {
            this.submitting = false;
          });
        }
      });
    },
    
    /** 重置表单 */
    resetForm() {
      this.form = {
        categoryId: null,
        title: '',
        description: '',
        evidenceFiles: '',
        contactInfo: '',
        location: '',
        occurTime: null,
        isAnonymous: '0',
        priorityLevel: '2'
      };
      this.$refs["form"].resetFields();
    },
    
    /** 跳转到我的线索 */
    goToMyClues() {
      this.$router.push('/portal/clue/my');
    }
  }
};
</script>

<style scoped lang="scss">
.clue-submit-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: calc(100vh - 84px);
}

.page-header {
  text-align: center;
  margin-bottom: 30px;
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

.submit-form-card {
  max-width: 800px;
  margin: 0 auto 20px;
  
  .form-section {
    margin-bottom: 30px;
    padding-bottom: 20px;
    border-bottom: 1px solid #f0f0f0;
    
    &:last-child {
      border-bottom: none;
    }
    
    h3 {
      font-size: 18px;
      color: #333;
      margin: 0 0 20px;
      padding-left: 10px;
      border-left: 3px solid #409EFF;
    }
  }
  
  .form-tip {
    font-size: 12px;
    color: #999;
    margin-top: 5px;
    line-height: 1.5;
  }
}

.tips-card {
  max-width: 800px;
  margin: 0 auto;
  
  .tips-list {
    margin: 0;
    padding-left: 20px;
    
    li {
      line-height: 2;
      color: #666;
      list-style-type: disc;
    }
  }
}
</style>

