import request from '@/utils/request'

// 获取首页统计数据
export function getDashboardStatistics() {
  return request({
    url: '/antifraud/dashboard/statistics',
    method: 'get'
  })
}

