<template>
  <div class="portal-layout">
    <portal-header :active-menu="activeMenu" />
    <div class="portal-content">
      <div :class="['content-wrapper', { 'with-container': useContainer }]">
        <slot></slot>
      </div>
    </div>
    <portal-footer />
  </div>
</template>

<script>
import PortalHeader from '@/components/PortalHeader'
import PortalFooter from '@/components/PortalFooter'

export default {
  name: 'PortalLayout',
  components: {
    PortalHeader,
    PortalFooter
  },
  props: {
    activeMenu: {
      type: String,
      default: ''
    },
    useContainer: {
      type: Boolean,
      default: true
    }
  }
}
</script>

<style lang="scss" scoped>
.portal-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f5f5;

  .portal-content {
    flex: 1;
    padding: 20px 0;

    .content-wrapper {
      &.with-container {
        max-width: 1200px;
        margin: 0 auto;
        padding: 0 20px;
      }
    }
  }
}
</style>

