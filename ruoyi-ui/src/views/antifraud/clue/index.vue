<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="线索编号" prop="clueNo">
        <el-input
          v-model="queryParams.clueNo"
          placeholder="请输入线索编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="线索标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入线索标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="处理状态" prop="processStatus">
        <el-select v-model="queryParams.processStatus" placeholder="请选择处理状态" clearable>
          <el-option label="待处理" value="0" />
          <el-option label="处理中" value="1" />
          <el-option label="已处理" value="2" />
          <el-option label="已关闭" value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="紧急程度" prop="priorityLevel">
        <el-select v-model="queryParams.priorityLevel" placeholder="请选择紧急程度" clearable>
          <el-option label="紧急" value="1" />
          <el-option label="一般" value="2" />
          <el-option label="不紧急" value="3" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['antifraud:clue:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['antifraud:clue:remove']"
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="clueList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="线索编号" align="center" prop="clueNo" width="150" />
      <el-table-column label="标题" align="center" prop="title" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="分类" align="center" prop="categoryName" width="120" />
      <el-table-column label="紧急程度" align="center" prop="priorityLevel" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.priorityLevel === '1'" type="danger">紧急</el-tag>
          <el-tag v-else-if="scope.row.priorityLevel === '2'" type="warning">一般</el-tag>
          <el-tag v-else type="info">不紧急</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="处理状态" align="center" prop="processStatus" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.processStatus === '0'" type="warning">待处理</el-tag>
          <el-tag v-else-if="scope.row.processStatus === '1'" type="primary">处理中</el-tag>
          <el-tag v-else-if="scope.row.processStatus === '2'" type="success">已处理</el-tag>
          <el-tag v-else type="info">已关闭</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="提交人" align="center" prop="submitUserName" width="120" />
      <el-table-column label="处理人" align="center" prop="assignToName" width="120" />
      <el-table-column label="提交时间" align="center" prop="submitTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.submitTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="350">
        <template slot-scope="scope">
          <!-- 查看按钮：所有状态都显示 -->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
            v-hasPermi="['antifraud:clue:query']"
          >查看</el-button>
          
          <!-- 分配按钮：待处理和处理中状态显示 -->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-user"
            @click="handleAssign(scope.row)"
            v-hasPermi="['antifraud:clue:assign']"
            v-if="scope.row.processStatus === '0' || scope.row.processStatus === '1'"
          >分配</el-button>
          
          <!-- 处理按钮：待处理和处理中状态显示（核心修复） -->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleProcess(scope.row)"
            v-hasPermi="['antifraud:clue:process']"
            v-if="scope.row.processStatus === '0' || scope.row.processStatus === '1'"
          >处理</el-button>
          
          <!-- 关闭按钮：除了已关闭状态都显示 -->
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleClose(scope.row)"
            v-hasPermi="['antifraud:clue:close']"
            v-if="scope.row.processStatus !== '3'"
          >关闭</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改线索对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="线索分类" prop="categoryId">
              <el-select v-model="form.categoryId" placeholder="请选择分类">
                <el-option
                  v-for="cat in categoryOptions"
                  :key="cat.id"
                  :label="cat.categoryName"
                  :value="cat.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="紧急程度" prop="priorityLevel">
              <el-select v-model="form.priorityLevel" placeholder="请选择紧急程度">
                <el-option label="紧急" value="1" />
                <el-option label="一般" value="2" />
                <el-option label="不紧急" value="3" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="线索标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入线索标题" />
        </el-form-item>
        <el-form-item label="线索描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="4" placeholder="请输入详细描述" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="联系方式" prop="contactInfo">
              <el-input v-model="form.contactInfo" placeholder="请输入联系方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="事发地点" prop="location">
              <el-input v-model="form.location" placeholder="请输入事发地点" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="发生时间" prop="occurTime">
              <el-date-picker
                v-model="form.occurTime"
                type="datetime"
                placeholder="选择发生时间"
                value-format="yyyy-MM-dd HH:mm:ss"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否匿名" prop="isAnonymous">
              <el-radio-group v-model="form.isAnonymous">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 查看详情对话框 -->
    <el-dialog title="线索详情" :visible.sync="viewOpen" width="900px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="线索编号">{{ detail.clueNo }}</el-descriptions-item>
        <el-descriptions-item label="线索分类">{{ detail.categoryName }}</el-descriptions-item>
        <el-descriptions-item label="线索标题" :span="2">{{ detail.title }}</el-descriptions-item>
        <el-descriptions-item label="线索描述" :span="2">{{ detail.description }}</el-descriptions-item>
        <el-descriptions-item label="联系方式">{{ detail.contactInfo }}</el-descriptions-item>
        <el-descriptions-item label="事发地点">{{ detail.location }}</el-descriptions-item>
        <el-descriptions-item label="发生时间">{{ parseTime(detail.occurTime) }}</el-descriptions-item>
        <el-descriptions-item label="紧急程度">
          <el-tag v-if="detail.priorityLevel === '1'" type="danger">紧急</el-tag>
          <el-tag v-else-if="detail.priorityLevel === '2'" type="warning">一般</el-tag>
          <el-tag v-else type="info">不紧急</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="处理状态">
          <el-tag v-if="detail.processStatus === '0'" type="warning">待处理</el-tag>
          <el-tag v-else-if="detail.processStatus === '1'" type="primary">处理中</el-tag>
          <el-tag v-else-if="detail.processStatus === '2'" type="success">已处理</el-tag>
          <el-tag v-else type="info">已关闭</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="是否匿名">{{ detail.isAnonymous === '1' ? '是' : '否' }}</el-descriptions-item>
        <el-descriptions-item label="提交人">{{ detail.submitUserName }}</el-descriptions-item>
        <el-descriptions-item label="提交时间">{{ parseTime(detail.submitTime) }}</el-descriptions-item>
        <el-descriptions-item label="处理人">{{ detail.assignToName }}</el-descriptions-item>
        <el-descriptions-item label="分配时间">{{ parseTime(detail.assignTime) }}</el-descriptions-item>
        <el-descriptions-item label="处理结果" :span="2">{{ detail.processResult }}</el-descriptions-item>
        <el-descriptions-item label="反馈内容" :span="2">{{ detail.feedbackContent }}</el-descriptions-item>
        <el-descriptions-item label="证据文件" :span="2">
          <div v-if="detail.evidenceFiles && detail.evidenceFiles.trim()">
            <div v-for="(file, index) in getEvidenceFileList(detail.evidenceFiles)" :key="index" style="margin-bottom: 5px;">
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

      <el-divider content-position="left">处理历史</el-divider>
      <el-timeline v-if="processList.length > 0">
        <el-timeline-item
          v-for="process in processList"
          :key="process.id"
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
              <el-descriptions-item label="处理材料" v-if="process.processFiles">
                <div style="margin-bottom: 5px;">
                  <el-tag size="mini" type="success">
                    <i class="el-icon-folder-checked"></i> 已上传 {{ process.materialCount || getProcessFileList(process.processFiles).length }} 个文件
                  </el-tag>
                  <el-tag 
                    v-if="process.materialStatus === '0'" 
                    size="mini" 
                    type="warning" 
                    style="margin-left: 5px;">
                    待审核
                  </el-tag>
                  <el-tag 
                    v-else-if="process.materialStatus === '1'" 
                    size="mini" 
                    type="success" 
                    style="margin-left: 5px;">
                    已通过
                  </el-tag>
                  <el-tag 
                    v-else-if="process.materialStatus === '2'" 
                    size="mini" 
                    type="danger" 
                    style="margin-left: 5px;">
                    不完整
                  </el-tag>
                </div>
                <div v-for="(file, index) in getProcessFileList(process.processFiles)" :key="index" style="margin-bottom: 5px;">
                  <a :href="file" target="_blank" style="color: #409EFF; text-decoration: none;">
                    <i class="el-icon-paperclip"></i> 处理材料{{ index + 1 }}
                  </a>
                </div>
              </el-descriptions-item>
              <el-descriptions-item label="审核状态" v-if="process.processStatus">
                <el-tag v-if="process.processStatus === '0'" type="warning">待审核</el-tag>
                <el-tag v-else-if="process.processStatus === '1'" type="success">已通过</el-tag>
                <el-tag v-else-if="process.processStatus === '2'" type="danger">已驳回</el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="审核意见" v-if="process.auditRemark">
                <div style="white-space: pre-wrap; word-break: break-all; color: #E6A23C;">
                  {{ process.auditRemark }}
                </div>
              </el-descriptions-item>
            </el-descriptions>
            
            <!-- 审核按钮（仅待审核状态显示） -->
            <div v-if="process.processStatus === '0' && process.processType === '2'" style="margin-top: 15px; text-align: right;">
              <el-button
                type="success"
                size="small"
                icon="el-icon-check"
                @click="handleAudit(process.id, '1')"
              >审核通过</el-button>
              <el-button
                type="warning"
                size="small"
                icon="el-icon-close"
                @click="handleAudit(process.id, '2')"
              >审核驳回</el-button>
            </div>
          </el-card>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-else description="暂无处理历史" :image-size="80"></el-empty>

      <div slot="footer" class="dialog-footer">
        <el-button @click="viewOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 分配线索对话框 -->
    <el-dialog title="分配线索" :visible.sync="assignOpen" width="500px" append-to-body>
      <el-form ref="assignForm" :model="assignForm" label-width="100px">
        <el-form-item label="处理人" prop="assignTo">
          <el-select v-model="assignForm.assignTo" placeholder="请选择处理人" filterable>
            <el-option
              v-for="user in userOptions"
              :key="user.userId"
              :label="user.nickName"
              :value="user.userId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="assignForm.processContent" type="textarea" placeholder="请输入分配备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitAssign">确 定</el-button>
        <el-button @click="assignOpen = false">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 处理线索对话框 -->
    <el-dialog title="处理线索" :visible.sync="processOpen" width="700px" append-to-body>
      <el-alert
        title="⚠️ 重要提示"
        type="warning"
        description="为确保处理流程可追溯、可审计，处理线索时必须上传处理材料（如：调查记录、处理凭证、证据截图等）"
        :closable="false"
        show-icon
        style="margin-bottom: 20px;">
      </el-alert>
      
      <el-form ref="processForm" :model="processForm" :rules="processRules" label-width="120px">
        <el-form-item label="处理结果" prop="processResult">
          <el-input 
            v-model="processForm.processResult" 
            type="textarea" 
            :rows="4" 
            placeholder="请详细描述处理结果（必填）" 
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
        
        <el-form-item label="处理说明" prop="processContent">
          <el-input 
            v-model="processForm.processContent" 
            type="textarea" 
            :rows="3"
            placeholder="请输入处理说明（必填）" 
            maxlength="1000"
            show-word-limit
          />
        </el-form-item>
        
        <el-form-item label="处理材料" prop="processFiles">
          <file-upload 
            v-model="processForm.processFiles"
            :limit="10"
            :fileSize="50"
            :fileType="['doc', 'docx', 'xls', 'xlsx', 'pdf', 'jpg', 'jpeg', 'png', 'gif', 'mp4', 'avi']"
          />
          <div style="color: #F56C6C; font-size: 12px; margin-top: 5px;">
            <i class="el-icon-warning"></i> 必须上传处理材料（至少1个文件），用于后期审计和追溯
          </div>
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitProcess" :loading="processSubmitting">
          <i class="el-icon-check"></i> 提交处理
        </el-button>
        <el-button @click="processOpen = false">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 审核对话框 -->
    <el-dialog title="审核线索处理" :visible.sync="auditOpen" width="600px" append-to-body>
      <el-form ref="auditForm" :model="auditForm" label-width="100px">
        <el-form-item label="审核结果" prop="auditStatus">
          <el-radio-group v-model="auditForm.auditStatus">
            <el-radio label="1">
              <el-tag type="success">审核通过</el-tag>
            </el-radio>
            <el-radio label="2">
              <el-tag type="warning">审核驳回</el-tag>
            </el-radio>
          </el-radio-group>
        </el-form-item>
        
        <el-alert
          v-if="auditForm.auditStatus === '2'"
          type="warning"
          :closable="false"
          show-icon
          style="margin-bottom: 20px;">
          <template slot="title">
            <span style="font-weight: bold;">注意：审核驳回后，线索将回到【处理中】状态，允许重新处理</span>
          </template>
        </el-alert>
        
        <el-form-item label="审核意见" prop="auditRemark">
          <el-input 
            v-model="auditForm.auditRemark" 
            type="textarea" 
            :rows="5"
            placeholder="请输入审核意见（必填）" 
            maxlength="500"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitAudit">确 定</el-button>
        <el-button @click="auditOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listClue, getClue, delClue, addClue, updateClue, assignClue, processClue, closeClue, getClueProcessList, auditClueProcess } from "@/api/antifraud/clue/index";
import { listClueCategory } from "@/api/antifraud/clue/category";
import { listUser } from "@/api/system/user";
import FileUpload from "@/components/FileUpload";

export default {
  name: "Clue",
  components: {
    FileUpload
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 线索列表
      clueList: [],
      // 分类选项
      categoryOptions: [],
      // 用户选项
      userOptions: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      viewOpen: false,
      assignOpen: false,
      processOpen: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        clueNo: null,
        title: null,
        processStatus: null,
        priorityLevel: null
      },
      // 表单参数
      form: {},
      detail: {},
      processList: [],
      assignForm: {},
      processForm: {},
      currentClueId: null,
      processSubmitting: false,
      // 审核对话框
      auditOpen: false,
      auditForm: {},
      currentProcessId: null,
      // 表单校验
      rules: {
        categoryId: [{ required: true, message: "请选择分类", trigger: "change" }],
        title: [{ required: true, message: "线索标题不能为空", trigger: "blur" }],
        description: [{ required: true, message: "线索描述不能为空", trigger: "blur" }]
      },
      // 处理表单校验规则
      processRules: {
        processResult: [
          { required: true, message: "处理结果不能为空", trigger: "blur" },
          { min: 10, message: "处理结果至少10个字符", trigger: "blur" }
        ],
        processContent: [
          { required: true, message: "处理说明不能为空", trigger: "blur" },
          { min: 10, message: "处理说明至少10个字符", trigger: "blur" }
        ],
        processFiles: [
          { required: true, message: "必须上传处理材料", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getCategoryOptions();
    this.getUserOptions();
  },
  methods: {
    /** 查询线索列表 */
    getList() {
      this.loading = true;
      listClue(this.queryParams).then(response => {
        this.clueList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 获取分类选项 */
    getCategoryOptions() {
      listClueCategory({ status: '0' }).then(response => {
        this.categoryOptions = response.rows;
      });
    },
    /** 获取用户选项 */
    getUserOptions() {
      listUser({}).then(response => {
        this.userOptions = response.rows;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        categoryId: null,
        title: null,
        description: null,
        contactInfo: null,
        location: null,
        occurTime: null,
        isAnonymous: "0",
        priorityLevel: "2",
        remark: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加线索";
    },
    /** 查看详情 */
    handleView(row) {
      getClue(row.id).then(response => {
        this.detail = response.data;
        this.viewOpen = true;
        // 加载处理历史
        getClueProcessList(row.id).then(res => {
          this.processList = res.data;
        });
      });
    },
    /** 分配线索 */
    handleAssign(row) {
      this.currentClueId = row.id;
      this.assignForm = {
        assignTo: null,
        processContent: ''
      };
      this.assignOpen = true;
    },
    /** 提交分配 */
    submitAssign() {
      if (!this.assignForm.assignTo) {
        this.$modal.msgWarning("请选择处理人");
        return;
      }
      assignClue(this.currentClueId, this.assignForm.assignTo, this.assignForm.processContent).then(() => {
        this.$modal.msgSuccess("分配成功");
        this.assignOpen = false;
        this.getList();
      });
    },
    /** 处理线索 */
    handleProcess(row) {
      this.currentClueId = row.id;
      this.processForm = {
        processResult: '',
        processContent: '',
        processFiles: ''
      };
      this.processOpen = true;
      this.$nextTick(() => {
        this.$refs.processForm && this.$refs.processForm.clearValidate();
      });
    },
    /** 提交处理 */
    submitProcess() {
      this.$refs.processForm.validate(valid => {
        if (!valid) {
          return false;
        }
        
        // 再次验证处理材料
        if (!this.processForm.processFiles || this.processForm.processFiles.trim() === '') {
          this.$modal.msgWarning("处理线索必须上传处理材料！");
          return false;
        }
        
        this.processSubmitting = true;
        processClue(this.currentClueId, this.processForm.processResult, this.processForm.processContent).then(() => {
          this.$modal.msgSuccess("处理成功，处理材料已记录，可供后期审计追溯");
          this.processOpen = false;
          this.processSubmitting = false;
          this.getList();
          // 清空表单
          this.processForm = {
            processResult: '',
            processContent: '',
            processFiles: ''
          };
        }).catch(() => {
          this.processSubmitting = false;
        });
      });
    },
    /** 关闭线索 */
    handleClose(row) {
      this.$modal.confirm('是否确认关闭该线索？').then(() => {
        return closeClue(row.id, '线索已关闭');
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("关闭成功");
      }).catch(() => {});
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateClue(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addClue(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除选中的线索？').then(function() {
        return delClue(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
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
    },
    /** 审核处理记录 */
    handleAudit(processId, auditStatus) {
      this.currentProcessId = processId;
      this.auditForm = {
        auditStatus: auditStatus,
        auditRemark: ''
      };
      this.auditOpen = true;
    },
    /** 提交审核 */
    submitAudit() {
      if (!this.auditForm.auditRemark || this.auditForm.auditRemark.trim() === '') {
        this.$modal.msgWarning("请输入审核意见");
        return;
      }
      
      const statusText = this.auditForm.auditStatus === '1' ? '通过' : '驳回';
      this.$modal.confirm(`确认审核${statusText}该处理记录吗？`).then(() => {
        return auditClueProcess(this.currentProcessId, this.auditForm.auditStatus, this.auditForm.auditRemark);
      }).then(() => {
        this.$modal.msgSuccess("审核成功");
        this.auditOpen = false;
        // 刷新处理历史
        this.getClueProcess(this.detail.id);
        // 刷新列表
        this.getList();
      });
    }
  }
};
</script>
