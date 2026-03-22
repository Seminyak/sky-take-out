<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类" prop="categoryId">
        <el-select v-model="queryParams.categoryId" placeholder="请选择分类" clearable>
          <el-option
            v-for="category in categoryList"
            :key="category.id"
            :label="category.categoryName"
            :value="category.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="内容类型" prop="contentType">
        <el-select v-model="queryParams.contentType" placeholder="请选择内容类型" clearable>
          <el-option
            v-for="dict in dict.type.knowledge_content_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="发布状态" prop="publishStatus">
        <el-select v-model="queryParams.publishStatus" placeholder="请选择发布状态" clearable>
          <el-option
            v-for="dict in dict.type.publish_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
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
          v-hasPermi="['antifraud:knowledge:add']"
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
          v-hasPermi="['antifraud:knowledge:remove']"
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="knowledgeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="标题" align="center" prop="title" :show-overflow-tooltip="true" />
      <el-table-column label="分类" align="center" prop="categoryName" width="120" />
      <el-table-column label="内容类型" align="center" prop="contentType" width="100">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.knowledge_content_type" :value="scope.row.contentType"/>
        </template>
      </el-table-column>
      <el-table-column label="作者" align="center" prop="author" width="100" />
      <el-table-column label="浏览" align="center" prop="viewCount" width="80" />
      <el-table-column label="置顶" align="center" prop="isTop" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.isTop === '1'" type="danger">是</el-tag>
          <el-tag v-else type="info">否</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="推荐" align="center" prop="isRecommend" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.isRecommend === '1'" type="warning">是</el-tag>
          <el-tag v-else type="info">否</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发布状态" align="center" prop="publishStatus" width="100">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.publish_status" :value="scope.row.publishStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="发布时间" align="center" prop="publishTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.publishTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="300" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['antifraud:knowledge:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['antifraud:knowledge:remove']"
          >删除</el-button>
          <el-dropdown size="mini" @command="(command) => handleCommand(command, scope.row)" v-hasPermi="['antifraud:knowledge:audit', 'antifraud:knowledge:publish', 'antifraud:knowledge:offline', 'antifraud:knowledge:top', 'antifraud:knowledge:recommend']">
            <el-button size="mini" type="text" icon="el-icon-d-arrow-right">更多</el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="audit" icon="el-icon-check" v-if="scope.row.publishStatus === '1'" v-hasPermi="['antifraud:knowledge:audit']">审核</el-dropdown-item>
              <el-dropdown-item command="publish" icon="el-icon-upload2" v-if="scope.row.publishStatus === '0'" v-hasPermi="['antifraud:knowledge:publish']">提交审核</el-dropdown-item>
              <el-dropdown-item command="offline" icon="el-icon-download" v-if="scope.row.publishStatus === '2'" v-hasPermi="['antifraud:knowledge:offline']">下架</el-dropdown-item>
              <el-dropdown-item :command="scope.row.isTop === '1' ? 'cancelTop' : 'top'" :icon="scope.row.isTop === '1' ? 'el-icon-bottom' : 'el-icon-top'" v-hasPermi="['antifraud:knowledge:top']">{{ scope.row.isTop === '1' ? '取消置顶' : '置顶' }}</el-dropdown-item>
              <el-dropdown-item :command="scope.row.isRecommend === '1' ? 'cancelRecommend' : 'recommend'" :icon="scope.row.isRecommend === '1' ? 'el-icon-star-off' : 'el-icon-star-on'" v-hasPermi="['antifraud:knowledge:recommend']">{{ scope.row.isRecommend === '1' ? '取消推荐' : '推荐' }}</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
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

    <!-- 添加或修改反诈知识对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="900px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="分类" prop="categoryId">
              <el-select v-model="form.categoryId" placeholder="请选择分类">
                <el-option
                  v-for="category in categoryList"
                  :key="category.id"
                  :label="category.categoryName"
                  :value="category.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="内容类型" prop="contentType">
              <el-select v-model="form.contentType" placeholder="请选择内容类型">
                <el-option
                  v-for="dict in dict.type.knowledge_content_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="封面图片" prop="coverImage">
          <image-upload v-model="form.coverImage"/>
        </el-form-item>
        <el-form-item label="文章内容" prop="content" v-if="form.contentType === '1'">
          <editor v-model="form.content" :min-height="192"/>
        </el-form-item>
        <el-form-item label="媒体文件" prop="mediaUrl" v-if="form.contentType === '2' || form.contentType === '3'">
          <file-upload v-model="form.mediaUrl"/>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input v-model="form.author" placeholder="请输入作者" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="来源" prop="source">
              <el-input v-model="form.source" placeholder="请输入来源" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="标签" prop="tags">
          <el-input v-model="form.tags" placeholder="请输入标签，多个用逗号分隔" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 审核对话框 -->
    <el-dialog title="知识审核" :visible.sync="auditOpen" width="500px" append-to-body>
      <el-form ref="auditForm" :model="auditForm" label-width="100px">
        <el-form-item label="审核意见">
          <el-input v-model="auditForm.auditRemark" type="textarea" placeholder="请输入审核意见" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="success" @click="handleAuditPass">审核通过</el-button>
        <el-button type="danger" @click="handleAuditReject">审核拒绝</el-button>
        <el-button @click="auditOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listKnowledge, getKnowledge, delKnowledge, addKnowledge, updateKnowledge, auditPass, auditReject, publishKnowledge, offlineKnowledge, toggleTop, toggleRecommend } from "@/api/antifraud/knowledge/index";
import { listCategory } from "@/api/antifraud/knowledge/category";
import Editor from "@/components/Editor";
import ImageUpload from "@/components/ImageUpload";
import FileUpload from "@/components/FileUpload";

export default {
  name: "AntiFraudKnowledge",
  dicts: ['knowledge_content_type', 'publish_status'],
  components: { Editor, ImageUpload, FileUpload },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 反诈知识表格数据
      knowledgeList: [],
      // 分类列表
      categoryList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 审核对话框
      auditOpen: false,
      // 审核表单
      auditForm: {
        id: null,
        auditRemark: ''
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: null,
        categoryId: null,
        contentType: null,
        publishStatus: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        categoryId: [
          { required: true, message: "分类不能为空", trigger: "change" }
        ],
        title: [
          { required: true, message: "标题不能为空", trigger: "blur" }
        ],
        contentType: [
          { required: true, message: "内容类型不能为空", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getCategoryList();
  },
  methods: {
    /** 查询反诈知识列表 */
    getList() {
      this.loading = true;
      listKnowledge(this.queryParams).then(response => {
        this.knowledgeList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询分类列表 */
    getCategoryList() {
      listCategory().then(response => {
        this.categoryList = response.data;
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
        contentType: null,
        coverImage: null,
        content: null,
        mediaUrl: null,
        author: null,
        source: null,
        tags: null,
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
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加反诈知识";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getKnowledge(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改反诈知识";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateKnowledge(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addKnowledge(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除反诈知识编号为"' + ids + '"的数据项？').then(function() {
        return delKnowledge(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 更多操作 */
    handleCommand(command, row) {
      switch (command) {
        case 'audit':
          this.handleAudit(row);
          break;
        case 'publish':
          this.handlePublish(row);
          break;
        case 'offline':
          this.handleOffline(row);
          break;
        case 'top':
          this.handleToggleTop(row, '1');
          break;
        case 'cancelTop':
          this.handleToggleTop(row, '0');
          break;
        case 'recommend':
          this.handleToggleRecommend(row, '1');
          break;
        case 'cancelRecommend':
          this.handleToggleRecommend(row, '0');
          break;
      }
    },
    /** 审核 */
    handleAudit(row) {
      this.auditForm.id = row.id;
      this.auditForm.auditRemark = '';
      this.auditOpen = true;
    },
    /** 审核通过 */
    handleAuditPass() {
      auditPass(this.auditForm.id, this.auditForm.auditRemark).then(() => {
        this.$modal.msgSuccess("审核通过");
        this.auditOpen = false;
        this.getList();
      });
    },
    /** 审核拒绝 */
    handleAuditReject() {
      if (!this.auditForm.auditRemark) {
        this.$modal.msgError("审核拒绝时必须填写审核意见");
        return;
      }
      auditReject(this.auditForm.id, this.auditForm.auditRemark).then(() => {
        this.$modal.msgSuccess("审核拒绝");
        this.auditOpen = false;
        this.getList();
      });
    },
    /** 提交审核 */
    handlePublish(row) {
      this.$modal.confirm('是否确认提交审核"' + row.title + '"？').then(function() {
        return publishKnowledge(row.id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("提交成功");
      }).catch(() => {});
    },
    /** 下架 */
    handleOffline(row) {
      this.$modal.confirm('是否确认下架"' + row.title + '"？').then(function() {
        return offlineKnowledge(row.id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("下架成功");
      }).catch(() => {});
    },
    /** 置顶 */
    handleToggleTop(row, isTop) {
      const text = isTop === '1' ? '置顶' : '取消置顶';
      this.$modal.confirm('是否确认' + text + '"' + row.title + '"？').then(function() {
        return toggleTop(row.id, isTop);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess(text + "成功");
      }).catch(() => {});
    },
    /** 推荐 */
    handleToggleRecommend(row, isRecommend) {
      const text = isRecommend === '1' ? '推荐' : '取消推荐';
      this.$modal.confirm('是否确认' + text + '"' + row.title + '"？').then(function() {
        return toggleRecommend(row.id, isRecommend);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess(text + "成功");
      }).catch(() => {});
    }
  }
};
</script>

