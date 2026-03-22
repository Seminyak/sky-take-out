import request from '@/utils/request'

// 查询线索信息列表
export function listClue(query) {
  return request({
    url: '/antifraud/clue/list',
    method: 'get',
    params: query
  })
}

// 查询线索信息详细
export function getClue(id) {
  return request({
    url: '/antifraud/clue/' + id,
    method: 'get'
  })
}

// 新增线索信息
export function addClue(data) {
  return request({
    url: '/antifraud/clue',
    method: 'post',
    data: data
  })
}

// 修改线索信息
export function updateClue(data) {
  return request({
    url: '/antifraud/clue',
    method: 'put',
    data: data
  })
}

// 删除线索信息
export function delClue(id) {
  return request({
    url: '/antifraud/clue/' + id,
    method: 'delete'
  })
}

// 导出线索信息
export function exportClue(query) {
  return request({
    url: '/antifraud/clue/export',
    method: 'post',
    params: query
  })
}

// 分配线索
export function assignClue(id, assignTo, processContent) {
  return request({
    url: `/antifraud/clue/assign/${id}/${assignTo}`,
    method: 'put',
    data: { processContent }
  })
}

// 处理线索
export function processClue(id, processResult, processContent) {
  return request({
    url: `/antifraud/clue/process/${id}`,
    method: 'put',
    data: { processResult, processContent }
  })
}

// 反馈线索
export function feedbackClue(id, feedbackContent, processContent) {
  return request({
    url: `/antifraud/clue/feedback/${id}`,
    method: 'put',
    data: { feedbackContent, processContent }
  })
}

// 关闭线索
export function closeClue(id, processContent) {
  return request({
    url: `/antifraud/clue/close/${id}`,
    method: 'put',
    data: { processContent }
  })
}

// 查询线索处理记录
export function getClueProcessList(id) {
  return request({
    url: `/antifraud/clue/process/${id}`,
    method: 'get'
  })
}

// 统计线索（按状态）
export function statisticsByStatus() {
  return request({
    url: '/antifraud/clue/statistics/status',
    method: 'get'
  })
}

// 统计线索（按分类）
export function statisticsByCategory() {
  return request({
    url: '/antifraud/clue/statistics/category',
    method: 'get'
  })
}

// 审核线索处理记录
export function auditClueProcess(processId, auditStatus, auditRemark) {
  return request({
    url: `/antifraud/clue/audit/${processId}`,
    method: 'put',
    data: { auditStatus, auditRemark }
  })
}