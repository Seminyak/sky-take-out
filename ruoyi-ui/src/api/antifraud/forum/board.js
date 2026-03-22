import request from '@/utils/request'

// 查询论坛板块列表
export function listBoard(query) {
  return request({
    url: '/antifraud/forum/board/list',
    method: 'get',
    params: query
  })
}

// 查询论坛板块详细
export function getBoard(id) {
  return request({
    url: '/antifraud/forum/board/' + id,
    method: 'get'
  })
}

// 新增论坛板块
export function addBoard(data) {
  return request({
    url: '/antifraud/forum/board',
    method: 'post',
    data: data
  })
}

// 修改论坛板块
export function updateBoard(data) {
  return request({
    url: '/antifraud/forum/board',
    method: 'put',
    data: data
  })
}

// 删除论坛板块
export function delBoard(id) {
  return request({
    url: '/antifraud/forum/board/' + id,
    method: 'delete'
  })
}
