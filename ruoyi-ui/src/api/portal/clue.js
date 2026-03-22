import request from '@/utils/request'

// 上报线索
export function submitClue(data) {
  return request({
    url: '/portal/clue/submit',
    method: 'post',
    data: data
  })
}

// 查询我的线索列表
export function myClueList(query) {
  return request({
    url: '/portal/clue/myList',
    method: 'get',
    params: query
  })
}

// 查询我的线索详情
export function getClueDetail(id) {
  return request({
    url: '/portal/clue/detail/' + id,
    method: 'get'
  })
}

// 查询线索处理记录
export function getClueProcessList(id) {
  return request({
    url: '/portal/clue/process/' + id,
    method: 'get'
  })
}

// 查询线索分类列表（前台接口）
export function listClueCategories() {
  return request({
    url: '/portal/clue/categories',
    method: 'get'
  })
}

