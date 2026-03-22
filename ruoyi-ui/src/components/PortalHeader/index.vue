<template>
  <div class="portal-header">
    <div class="header-content">
      <div class="logo" @click="navigateToHome">
        <img src="@/assets/logo/logo.png" alt="Logo" class="logo-img">
        <span class="logo-title">社区反诈平台</span>
      </div>
      <div class="nav-menu">
        <el-menu
          :default-active="activeMenu"
          mode="horizontal"
          background-color="#409EFF"
          text-color="#fff"
          active-text-color="#ffd04b"
          @select="handleMenuSelect"
        >
          <el-menu-item index="home">首页</el-menu-item>
          <el-menu-item index="knowledge">反诈知识</el-menu-item>
          <el-menu-item index="clue">线索上报</el-menu-item>
          <el-menu-item index="forum">社区论坛</el-menu-item>
          <el-menu-item index="notice">公告通知</el-menu-item>
        </el-menu>
      </div>
      <div class="user-info">
        <el-dropdown @command="handleCommand">
          <span class="el-dropdown-link">
            <el-avatar :size="32" :src="avatar"></el-avatar>
            <span class="user-name">{{ nickName }}</span>
            <i class="el-icon-arrow-down el-icon--right"></i>
          </span>
          <el-dropdown-menu slot="dropdown">
            <el-dropdown-item command="profile">个人中心</el-dropdown-item>
            <el-dropdown-item command="myClue">我的线索</el-dropdown-item>
            <el-dropdown-item command="myPost">我的帖子</el-dropdown-item>
            <el-dropdown-item command="myCollect">我的收藏</el-dropdown-item>
            <el-dropdown-item command="backend" v-if="isAdmin" divided>管理后台</el-dropdown-item>
            <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PortalHeader',
  props: {
    activeMenu: {
      type: String,
      default: 'home'
    }
  },
  computed: {
    nickName() {
      return this.$store.getters.nickName || '用户'
    },
    avatar() {
      return this.$store.getters.avatar || require('@/assets/images/profile.jpg')
    },
    isAdmin() {
      const roles = this.$store.getters.roles || []
      return roles.includes('admin') || roles.includes('community_admin')
    }
  },
  methods: {
    navigateToHome() {
      this.$router.push('/portal/index')
    },
    handleMenuSelect(index) {
      const pathMap = {
        'home': '/portal/index',
        'knowledge': '/portal/knowledge',
        'clue': '/portal/clue/submit',
        'forum': '/portal/forum',
        'notice': '/portal/notice'
      }
      if (pathMap[index] && this.$route.path !== pathMap[index]) {
        this.$router.push(pathMap[index])
      }
    },
    handleCommand(command) {
      const commandMap = {
        'profile': '/portal/profile',
        'myClue': '/portal/clue/my',
        'myPost': '/portal/forum/my',
        'myCollect': '/portal/knowledge/collect',
        'backend': '/index'
      }
      
      if (command === 'logout') {
        this.$confirm('确定退出登录吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$store.dispatch('LogOut').then(() => {
            location.href = '/index'
          })
        }).catch(() => {})
      } else if (commandMap[command]) {
        this.$router.push(commandMap[command])
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.portal-header {
  background-color: #409EFF;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;

  .header-content {
    max-width: 1200px;
    margin: 0 auto;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 20px;

    .logo {
      display: flex;
      align-items: center;
      color: #fff;
      cursor: pointer;
      transition: opacity 0.3s;

      &:hover {
        opacity: 0.8;
      }

      .logo-img {
        width: 32px;
        height: 32px;
        margin-right: 10px;
      }

      .logo-title {
        font-size: 18px;
        font-weight: bold;
      }
    }

    .nav-menu {
      flex: 1;
      display: flex;
      justify-content: center;

      ::v-deep .el-menu {
        border: none;
      }

      ::v-deep .el-menu-item {
        &:hover {
          background-color: rgba(255, 255, 255, 0.1) !important;
        }
      }
    }

    .user-info {
      .el-dropdown-link {
        display: flex;
        align-items: center;
        color: #fff;
        cursor: pointer;
        transition: opacity 0.3s;

        &:hover {
          opacity: 0.8;
        }

        .user-name {
          margin: 0 8px;
          font-size: 14px;
        }
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .portal-header {
    .header-content {
      flex-wrap: wrap;

      .logo {
        order: 1;
      }

      .user-info {
        order: 2;
      }

      .nav-menu {
        order: 3;
        width: 100%;
        margin-top: 10px;
      }
    }
  }
}
</style>

