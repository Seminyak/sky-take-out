import request from '@/utils/request'

// 查询线索分类列表
export function listClueCategory(query) {
  return request({
    url: '/antifraud/clue/category/list',
    method: 'get',
    params: query
  })
}

// 查询线索分类树
export function treeClueCategory() {
  return request({
    url: '/antifraud/clue/category/tree',
    method: 'get'
  })
}

// 查询线索分类详细
export function getClueCategory(id) {
  return request({
    url: '/antifraud/clue/category/' + id,
    method: 'get'
  })
}

// 新增线索分类
export function addClueCategory(data) {
  return request({
    url: '/antifraud/clue/category',
    method: 'post',
    data: data
  })
}

// 修改线索分类
export function updateClueCategory(data) {
  return request({
    url: '/antifraud/clue/category',
    method: 'put',
    data: data
  })
}

// 删除线索分类
export function delClueCategory(id) {
  return request({
    url: '/antifraud/clue/category/' + id,
    method: 'delete'
  })
}
