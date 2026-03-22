import request from '@/utils/request'

// 查询知识评论列表
export function listComment(query) {
  return request({
    url: '/antifraud/knowledge/comment/list',
    method: 'get',
    params: query
  })
}

// 查询知识评论详细
export function getComment(id) {
  return request({
    url: '/antifraud/knowledge/comment/' + id,
    method: 'get'
  })
}

// 新增知识评论
export function addComment(data) {
  return request({
    url: '/antifraud/knowledge/comment',
    method: 'post',
    data: data
  })
}

// 修改知识评论
export function updateComment(data) {
  return request({
    url: '/antifraud/knowledge/comment',
    method: 'put',
    data: data
  })
}

// 删除知识评论
export function delComment(id) {
  return request({
    url: '/antifraud/knowledge/comment/' + id,
    method: 'delete'
  })
}

// 查询评论树
export function getCommentTree(knowledgeId) {
  return request({
    url: '/antifraud/knowledge/comment/tree/' + knowledgeId,
    method: 'get'
  })
}

// 发表评论
export function publishComment(data) {
  return request({
    url: '/antifraud/knowledge/comment/publish',
    method: 'post',
    data: data
  })
}

// 评论点赞
export function likeComment(id) {
  return request({
    url: '/antifraud/knowledge/comment/like/' + id,
    method: 'post'
  })
}

// 取消点赞
export function unlikeComment(id) {
  return request({
    url: '/antifraud/knowledge/comment/unlike/' + id,
    method: 'post'
  })
}

// 审核评论
export function auditComment(id, status) {
  return request({
    url: `/antifraud/knowledge/comment/audit/${id}/${status}`,
    method: 'put'
  })
}

// 统计评论数
export function countComment(knowledgeId) {
  return request({
    url: '/antifraud/knowledge/comment/count/' + knowledgeId,
    method: 'get'
  })
}

