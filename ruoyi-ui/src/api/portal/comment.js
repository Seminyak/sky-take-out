import request from '@/utils/request'

// 获取评论树
export function getCommentTree(knowledgeId) {
  return request({
    url: '/portal/knowledge/comment/tree/' + knowledgeId,
    method: 'get'
  })
}

// 发布评论
export function publishComment(data) {
  return request({
    url: '/portal/knowledge/comment',
    method: 'post',
    data: data
  })
}

// 点赞评论
export function likeComment(id) {
  return request({
    url: '/portal/knowledge/comment/like/' + id,
    method: 'put'
  })
}

