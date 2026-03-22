import request from '@/utils/request'

// 查询已发布知识列表
export function listPublishedKnowledge(query) {
  return request({
    url: '/portal/knowledge/list',
    method: 'get',
    params: query
  })
}

// 查询知识详细
export function getKnowledge(id) {
  return request({
    url: '/portal/knowledge/' + id,
    method: 'get'
  })
}

// 获取推荐知识
export function getRecommendKnowledge(limit) {
  return request({
    url: '/portal/knowledge/recommend',
    method: 'get',
    params: { limit }
  })
}

// 搜索知识
export function searchKnowledge(keyword, categoryId, contentType) {
  return request({
    url: '/portal/knowledge/search',
    method: 'get',
    params: {
      keyword,
      categoryId,
      contentType
    }
  })
}

