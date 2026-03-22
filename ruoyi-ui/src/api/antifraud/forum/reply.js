import request from '@/utils/request'

// 查询论坛回复列表
export function listReply(query) {
  return request({
    url: '/antifraud/forum/reply/list',
    method: 'get',
    params: query
  })
}

// 查询帖子的回复列表（树形）
export function getReplyTree(postId) {
  return request({
    url: '/antifraud/forum/reply/tree/' + postId,
    method: 'get'
  })
}

// 查询我的回复列表
export function listMyReplies(query) {
  return request({
    url: '/antifraud/forum/reply/myReplies',
    method: 'get',
    params: query
  })
}

// 查询论坛回复详细
export function getReply(id) {
  return request({
    url: '/antifraud/forum/reply/' + id,
    method: 'get'
  })
}

// 发布回复
export function publishReply(data) {
  return request({
    url: '/antifraud/forum/reply/publish',
    method: 'post',
    data: data
  })
}

// 新增论坛回复
export function addReply(data) {
  return request({
    url: '/antifraud/forum/reply',
    method: 'post',
    data: data
  })
}

// 修改论坛回复
export function updateReply(data) {
  return request({
    url: '/antifraud/forum/reply',
    method: 'put',
    data: data
  })
}

// 删除论坛回复
export function delReply(id) {
  return request({
    url: '/antifraud/forum/reply/' + id,
    method: 'delete'
  })
}

// 点赞回复
export function likeReply(id) {
  return request({
    url: '/antifraud/forum/reply/like/' + id,
    method: 'post'
  })
}

// 取消点赞
export function unlikeReply(id) {
  return request({
    url: '/antifraud/forum/reply/unlike/' + id,
    method: 'post'
  })
}

