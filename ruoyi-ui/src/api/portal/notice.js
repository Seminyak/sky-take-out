import request from '@/utils/request'

// 获取公告列表（已发布）
export function listNotices(query) {
  return request({
    url: '/portal/notice/list',
    method: 'get',
    params: query
  })
}

// 获取公告详情
export function getNoticeDetail(id) {
  return request({
    url: '/portal/notice/' + id,
    method: 'get'
  })
}

// 获取置顶公告
export function getTopNotices() {
  return request({
    url: '/portal/notice/top',
    method: 'get'
  })
}
