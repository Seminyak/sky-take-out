package com.ruoyi.web.controller.portal;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.antifraud.domain.AntiFraudNotice;
import com.ruoyi.antifraud.service.IAntiFraudNoticeService;

/**
 * 前台公告Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/portal/notice")
public class PortalNoticeController extends BaseController
{
    @Autowired
    private IAntiFraudNoticeService antiFraudNoticeService;

    /**
     * 获取已发布的公告列表
     */
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudNotice notice)
    {
        startPage();
        notice.setStatus("1"); // 只显示已发布的公告
        List<AntiFraudNotice> list = antiFraudNoticeService.selectPublishedNoticeList(notice);
        return getDataTable(list);
    }

    /**
     * 获取公告详情
     */
    @GetMapping("/{id}")
    public AjaxResult getDetail(@PathVariable Long id)
    {
        AntiFraudNotice notice = antiFraudNoticeService.selectAntiFraudNoticeById(id);
        if (notice != null && "1".equals(notice.getStatus()))
        {
            return success(notice);
        }
        return error("公告不存在或未发布");
    }

    /**
     * 获取最新公告（前N条）
     */
    @GetMapping("/latest")
    public AjaxResult getLatest(@RequestParam(defaultValue = "5") int limit)
    {
        List<AntiFraudNotice> list = antiFraudNoticeService.selectLatestNotices(limit);
        return success(list);
    }

    /**
     * 获取置顶公告
     */
    @GetMapping("/top")
    public AjaxResult getTopNotices()
    {
        List<AntiFraudNotice> list = antiFraudNoticeService.selectTopNotices();
        return success(list);
    }
}

