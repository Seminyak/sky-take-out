import router from './router'
import store from './store'
import { Message } from 'element-ui'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import { getToken } from '@/utils/auth'
import { isPathMatch } from '@/utils/validate'
import { isRelogin } from '@/utils/request'

NProgress.configure({ showSpinner: false })

const whiteList = ['/login', '/register']

const isWhiteList = (path) => {
  return whiteList.some(pattern => isPathMatch(pattern, path))
}

/**
 * 根据角色获取登录后默认跳转路径
 * @param {Array} roles - 用户角色数组
 * @returns {String} - 默认跳转路径
 */
function getDefaultPath(roles) {
  // 角色优先级：admin > community_admin > normal_user
  if (roles.includes('admin')) {
    // 超级管理员 -> 后台首页
    return '/index'
  } else if (roles.includes('community_admin')) {
    // 社区管理员 -> 后台首页（社区管理面板）
    return '/index'
  } else if (roles.includes('normal_user')) {
    // 普通用户 -> 前台首页
    return '/portal/index'
  }
  // 默认跳转到首页
  return '/index'
}

router.beforeEach((to, from, next) => {
  NProgress.start()
  if (getToken()) {
    to.meta.title && store.dispatch('settings/setTitle', to.meta.title)
    /* has token*/
    if (to.path === '/login') {
      next({ path: '/' })
      NProgress.done()
    } else if (isWhiteList(to.path)) {
      next()
    } else {
      if (store.getters.roles.length === 0) {
        isRelogin.show = true
        // 判断当前用户是否已拉取完user_info信息
        store.dispatch('GetInfo').then(() => {
          isRelogin.show = false
          const roles = store.getters.roles
          store.dispatch('GenerateRoutes').then(accessRoutes => {
            // 根据roles权限生成可访问的路由表
            router.addRoutes(accessRoutes) // 动态添加可访问路由表
            
            // 如果访问根路径，则根据角色跳转到对应的默认页面
            if (to.path === '/' || to.path === '/index') {
              const defaultPath = getDefaultPath(roles)
              next({ path: defaultPath, replace: true })
            } else {
              next({ ...to, replace: true }) // hack方法 确保addRoutes已完成
            }
          })
        }).catch(err => {
            store.dispatch('LogOut').then(() => {
              Message.error(err)
              next({ path: '/' })
            })
          })
      } else {
        // 已有角色信息，检查是否需要重定向到默认页面
        if (to.path === '/' || (to.path === '/index' && from.path === '/login')) {
          const roles = store.getters.roles
          const defaultPath = getDefaultPath(roles)
          if (to.path !== defaultPath) {
            next({ path: defaultPath, replace: true })
          } else {
            next()
          }
        } else {
          next()
        }
      }
    }
  } else {
    // 没有token
    if (isWhiteList(to.path)) {
      // 在免登录白名单，直接进入
      next()
    } else {
      next(`/login?redirect=${encodeURIComponent(to.fullPath)}`) // 否则全部重定向到登录页
      NProgress.done()
    }
  }
})

router.afterEach(() => {
  NProgress.done()
})
