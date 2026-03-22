import request from '@/utils/request'

// 收藏知识
export function collectKnowledge(knowledgeId) {
  return request({
    url: '/portal/knowledge/collect/' + knowledgeId,
    method: 'post'
  })
}

// 取消收藏
export function uncollectKnowledge(knowledgeId) {
  return request({
    url: '/portal/knowledge/collect/' + knowledgeId,
    method: 'delete'
  })
}

// 检查是否已收藏
export function isCollected(knowledgeId) {
  return request({
    url: '/portal/knowledge/collect/check/' + knowledgeId,
    method: 'get'
  })
}

// 获取我的收藏列表
export function getMyCollects(query) {
  return request({
    url: '/portal/knowledge/collect/my',
    method: 'get',
    params: query
  })
}

