package com.ruoyi.web.controller.antifraud;

import com.ruoyi.antifraud.domain.vo.DashboardStatisticsVO;
import com.ruoyi.antifraud.service.IDashboardService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页统计Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/antifraud/dashboard")
public class DashboardController extends BaseController
{
    @Autowired
    private IDashboardService dashboardService;

    /**
     * 获取首页统计数据
     */
    @GetMapping("/statistics")
    public AjaxResult getStatistics()
    {
        DashboardStatisticsVO statistics = dashboardService.getDashboardStatistics();
        return success(statistics);
    }
}

