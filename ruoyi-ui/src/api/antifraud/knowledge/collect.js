import request from '@/utils/request'

// 查询知识收藏列表
export function listCollect(query) {
  return request({
    url: '/antifraud/knowledge/collect/list',
    method: 'get',
    params: query
  })
}

// 查询知识收藏详细
export function getCollect(id) {
  return request({
    url: '/antifraud/knowledge/collect/' + id,
    method: 'get'
  })
}

// 新增知识收藏
export function addCollect(data) {
  return request({
    url: '/antifraud/knowledge/collect',
    method: 'post',
    data: data
  })
}

// 删除知识收藏
export function delCollect(id) {
  return request({
    url: '/antifraud/knowledge/collect/' + id,
    method: 'delete'
  })
}

// 收藏知识
export function collectKnowledge(knowledgeId) {
  return request({
    url: '/antifraud/knowledge/collect/collect/' + knowledgeId,
    method: 'post'
  })
}

// 取消收藏
export function uncollectKnowledge(knowledgeId) {
  return request({
    url: '/antifraud/knowledge/collect/uncollect/' + knowledgeId,
    method: 'delete'
  })
}

// 检查是否已收藏
export function isCollected(knowledgeId) {
  return request({
    url: '/antifraud/knowledge/collect/isCollected/' + knowledgeId,
    method: 'get'
  })
}

// 查询我的收藏列表
export function myCollectList(query) {
  return request({
    url: '/antifraud/knowledge/collect/myList',
    method: 'get',
    params: query
  })
}

// 统计知识收藏数
export function countCollect(knowledgeId) {
  return request({
    url: '/antifraud/knowledge/collect/count/' + knowledgeId,
    method: 'get'
  })
}

