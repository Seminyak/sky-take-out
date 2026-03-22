<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="板块" prop="boardId">
        <el-select v-model="queryParams.boardId" placeholder="请选择板块" clearable>
          <el-option
            v-for="board in boardOptions"
            :key="board.id"
            :label="board.boardName"
            :value="board.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="帖子标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入帖子标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="待审核" value="0" />
          <el-option label="已发布" value="1" />
          <el-option label="已隐藏" value="2" />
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
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['antifraud:forum:post:remove']"
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="postList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" width="60" />
      <el-table-column label="板块" align="center" prop="boardName" width="120" />
      <el-table-column label="帖子标题" align="center" prop="title" :show-overflow-tooltip="true" />
      <el-table-column label="发布人" align="center" prop="nickName" width="100" />
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.post_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="置顶" align="center" prop="isTop" width="60">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.isTop === '1'" type="danger" size="small">是</el-tag>
          <el-tag v-else type="info" size="small">否</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="精华" align="center" prop="isEssence" width="60">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.isEssence === '1'" type="warning" size="small">是</el-tag>
          <el-tag v-else type="info" size="small">否</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="浏览/点赞/回复" align="center" width="140">
        <template slot-scope="scope">
          <span>{{ scope.row.viewCount }}/{{ scope.row.likeCount }}/{{ scope.row.replyCount }}</span>
        </template>
      </el-table-column>
      <el-table-column label="发布时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="220">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status === '0'"
            size="mini"
            type="success"
            icon="el-icon-check"
            @click="handleAudit(scope.row, '1')"
            v-hasPermi="['antifraud:forum:post:audit']"
          >通过</el-button>
          <el-button
            v-if="scope.row.status === '0'"
            size="mini"
            type="danger"
            icon="el-icon-close"
            @click="handleAudit(scope.row, '2')"
            v-hasPermi="['antifraud:forum:post:audit']"
          >拒绝</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-top"
            @click="handleTop(scope.row)"
            v-hasPermi="['antifraud:forum:post:top']"
          >{{ scope.row.isTop === '1' ? '取消置顶' : '置顶' }}</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-star-off"
            @click="handleEssence(scope.row)"
            v-hasPermi="['antifraud:forum:post:essence']"
          >{{ scope.row.isEssence === '1' ? '取消精华' : '精华' }}</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['antifraud:forum:post:remove']"
          >删除</el-button>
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
  </div>
</template>

<script>
import { listPost, delPost, auditPost, topPost, essencePost } from "@/api/antifraud/forum/post";
import { listBoard } from "@/api/antifraud/forum/board";

export default {
  name: "Post",
  dicts: ['post_status'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      postList: [],
      boardOptions: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        boardId: null,
        title: null,
        status: null
      }
    };
  },
  created() {
    this.getList();
    this.loadBoardOptions();
  },
  methods: {
    getList() {
      this.loading = true;
      listPost(this.queryParams).then(response => {
        this.postList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    loadBoardOptions() {
      listBoard({}).then(response => {
        this.boardOptions = response.rows || [];
      });
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAudit(row, status) {
      const text = status === '1' ? '通过' : '隐藏';
      this.$modal.confirm('是否确认' + text + '该帖子？').then(() => {
        return auditPost(row.id, status);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess(text + "成功");
      }).catch(() => {});
    },
    handleTop(row) {
      const isTop = row.isTop === '1' ? '0' : '1';
      const text = isTop === '1' ? '置顶' : '取消置顶';
      this.$modal.confirm('是否确认' + text + '该帖子？').then(() => {
        return topPost(row.id, isTop);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess(text + "成功");
      }).catch(() => {});
    },
    handleEssence(row) {
      const isEssence = row.isEssence === '1' ? '0' : '1';
      const text = isEssence === '1' ? '设为精华' : '取消精华';
      this.$modal.confirm('是否确认' + text + '该帖子？').then(() => {
        return essencePost(row.id, isEssence);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess(text + "成功");
      }).catch(() => {});
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除选中的帖子？').then(() => {
        return delPost(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    }
  }
};
</script>

