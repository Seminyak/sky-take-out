import request from '@/utils/request'

// 查询反诈知识分类列表
export function listCategory(query) {
  return request({
    url: '/antifraud/knowledge/category/list',
    method: 'get',
    params: query
  })
}

// 查询反诈知识分类详细
export function getCategory(id) {
  return request({
    url: '/antifraud/knowledge/category/' + id,
    method: 'get'
  })
}

// 新增反诈知识分类
export function addCategory(data) {
  return request({
    url: '/antifraud/knowledge/category',
    method: 'post',
    data: data
  })
}

// 修改反诈知识分类
export function updateCategory(data) {
  return request({
    url: '/antifraud/knowledge/category',
    method: 'put',
    data: data
  })
}

// 删除反诈知识分类
export function delCategory(ids) {
  return request({
    url: '/antifraud/knowledge/category/' + ids,
    method: 'delete'
  })
}

