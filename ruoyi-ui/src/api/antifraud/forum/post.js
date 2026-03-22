import request from '@/utils/request'

// 查询论坛帖子列表
export function listPost(query) {
  return request({
    url: '/antifraud/forum/post/list',
    method: 'get',
    params: query
  })
}

// 查询论坛帖子详细
export function getPost(id) {
  return request({
    url: '/antifraud/forum/post/' + id,
    method: 'get'
  })
}

// 新增论坛帖子
export function addPost(data) {
  return request({
    url: '/antifraud/forum/post',
    method: 'post',
    data: data
  })
}

// 修改论坛帖子
export function updatePost(data) {
  return request({
    url: '/antifraud/forum/post',
    method: 'put',
    data: data
  })
}

// 删除论坛帖子
export function delPost(id) {
  return request({
    url: '/antifraud/forum/post/' + id,
    method: 'delete'
  })
}

// 审核帖子
export function auditPost(id, status) {
  return request({
    url: '/antifraud/forum/post/audit/' + id,
    method: 'put',
    data: { status }
  })
}

// 置顶帖子
export function topPost(id, isTop) {
  return request({
    url: '/antifraud/forum/post/top/' + id,
    method: 'put',
    data: { isTop }
  })
}

// 设置精华
export function essencePost(id, isEssence) {
  return request({
    url: '/antifraud/forum/post/essence/' + id,
    method: 'put',
    data: { isEssence }
  })
}
