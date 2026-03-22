import request from '@/utils/request'

// 查询分类列表
export function listCategory() {
  return request({
    url: '/portal/knowledge/category/list',
    method: 'get'
  })
}

// 查询分类树
export function getCategoryTree() {
  return request({
    url: '/portal/knowledge/category/tree',
    method: 'get'
  })
}

