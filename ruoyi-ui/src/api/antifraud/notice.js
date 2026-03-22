import request from '@/utils/request'

// 查询社区公告列表
export function listNotice(query) {
  return request({
    url: '/antifraud/notice/list',
    method: 'get',
    params: query
  })
}

// 查询社区公告详细
export function getNotice(id) {
  return request({
    url: '/antifraud/notice/' + id,
    method: 'get'
  })
}

// 新增社区公告
export function addNotice(data) {
  return request({
    url: '/antifraud/notice',
    method: 'post',
    data: data
  })
}

// 修改社区公告
export function updateNotice(data) {
  return request({
    url: '/antifraud/notice',
    method: 'put',
    data: data
  })
}

// 删除社区公告
export function delNotice(id) {
  return request({
    url: '/antifraud/notice/' + id,
    method: 'delete'
  })
}

// 发布公告
export function publishNotice(id) {
  return request({
    url: '/antifraud/notice/publish/' + id,
    method: 'put'
  })
}

// 置顶公告
export function topNotice(id, isTop) {
  return request({
    url: '/antifraud/notice/top/' + id,
    method: 'put',
    data: { isTop }
  })
}
