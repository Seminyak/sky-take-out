<template>
  <div class="portal-footer">
    <div class="container">
      <div class="footer-content">
        <div class="footer-links">
          <el-row :gutter="20">
            <el-col :xs="24" :sm="8">
              <h4>关于我们</h4>
              <p>社区反诈平台致力于提供反诈知识普及和线索上报服务，共建安全社区。</p>
            </el-col>
            <el-col :xs="24" :sm="8">
              <h4>快速链接</h4>
              <ul class="link-list">
                <li><a href="#" @click.prevent="navigateTo('/portal/index')">首页</a></li>
                <li><a href="#" @click.prevent="navigateTo('/portal/knowledge')">反诈知识</a></li>
                <li><a href="#" @click.prevent="navigateTo('/portal/forum')">社区论坛</a></li>
                <li><a href="#" @click.prevent="navigateTo('/portal/notice')">公告通知</a></li>
              </ul>
            </el-col>
            <el-col :xs="24" :sm="8">
              <h4>联系我们</h4>
              <ul class="link-list">
                <li><i class="el-icon-phone"></i> 客服热线：110</li>
                <li><i class="el-icon-message"></i> 邮箱：antifraud@community.com</li>
                <li><i class="el-icon-location"></i> 地址：XX市XX区XX街道</li>
              </ul>
            </el-col>
          </el-row>
        </div>
        <div class="footer-bottom">
          <p>Copyright © 2025 社区反诈平台 All Rights Reserved.</p>
          <p>网站备案号：XXX-XXXXXXXX-X</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PortalFooter',
  methods: {
    navigateTo(path) {
      if (this.$route.path !== path) {
        this.$router.push(path)
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.portal-footer {
  background-color: #2c3e50;
  color: #ecf0f1;
  padding: 40px 0 20px;
  margin-top: auto;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .footer-content {
    .footer-links {
      margin-bottom: 30px;

      h4 {
        font-size: 18px;
        margin-bottom: 15px;
        color: #fff;
        position: relative;
        padding-bottom: 10px;

        &::after {
          content: '';
          position: absolute;
          left: 0;
          bottom: 0;
          width: 40px;
          height: 2px;
          background-color: #409EFF;
        }
      }

      p {
        line-height: 1.8;
        color: #bdc3c7;
        font-size: 14px;
      }

      .link-list {
        list-style: none;
        padding: 0;
        margin: 0;

        li {
          margin-bottom: 10px;
          font-size: 14px;
          color: #bdc3c7;

          a {
            color: #bdc3c7;
            text-decoration: none;
            transition: color 0.3s;

            &:hover {
              color: #409EFF;
            }
          }

          i {
            margin-right: 8px;
            color: #409EFF;
          }
        }
      }
    }

    .footer-bottom {
      text-align: center;
      padding-top: 20px;
      border-top: 1px solid rgba(255, 255, 255, 0.1);

      p {
        margin: 5px 0;
        color: #95a5a6;
        font-size: 13px;
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .portal-footer {
    .footer-links {
      h4 {
        margin-top: 20px;

        &:first-child {
          margin-top: 0;
        }
      }
    }
  }
}
</style>

