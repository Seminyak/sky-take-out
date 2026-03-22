import request from '@/utils/request'

// 查询反诈知识列表
export function listKnowledge(query) {
  return request({
    url: '/antifraud/knowledge/list',
    method: 'get',
    params: query
  })
}

// 查询反诈知识详细
export function getKnowledge(id) {
  return request({
    url: '/antifraud/knowledge/' + id,
    method: 'get'
  })
}

// 新增反诈知识
export function addKnowledge(data) {
  return request({
    url: '/antifraud/knowledge',
    method: 'post',
    data: data
  })
}

// 修改反诈知识
export function updateKnowledge(data) {
  return request({
    url: '/antifraud/knowledge',
    method: 'put',
    data: data
  })
}

// 删除反诈知识
export function delKnowledge(ids) {
  return request({
    url: '/antifraud/knowledge/' + ids,
    method: 'delete'
  })
}

// 审核通过
export function auditPass(id, auditRemark) {
  return request({
    url: '/antifraud/knowledge/audit/pass/' + id,
    method: 'put',
    params: { auditRemark }
  })
}

// 审核拒绝
export function auditReject(id, auditRemark) {
  return request({
    url: '/antifraud/knowledge/audit/reject/' + id,
    method: 'put',
    params: { auditRemark }
  })
}

// 提交审核
export function publishKnowledge(id) {
  return request({
    url: '/antifraud/knowledge/publish/' + id,
    method: 'put'
  })
}

// 下架
export function offlineKnowledge(id) {
  return request({
    url: '/antifraud/knowledge/offline/' + id,
    method: 'put'
  })
}

// 置顶
export function toggleTop(id, isTop) {
  return request({
    url: '/antifraud/knowledge/top/' + id + '/' + isTop,
    method: 'put'
  })
}

// 推荐
export function toggleRecommend(id, isRecommend) {
  return request({
    url: '/antifraud/knowledge/recommend/' + id + '/' + isRecommend,
    method: 'put'
  })
}

