package com.ruoyi.antifraud.service;

import com.ruoyi.antifraud.domain.vo.DashboardStatisticsVO;

/**
 * 首页统计Service接口
 * 
 * @author ruoyi
 */
public interface IDashboardService
{
    /**
     * 获取首页统计数据
     * 
     * @return 统计数据
     */
    DashboardStatisticsVO getDashboardStatistics();
}

