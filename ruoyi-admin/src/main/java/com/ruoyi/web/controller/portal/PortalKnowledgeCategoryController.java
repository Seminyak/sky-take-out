package com.ruoyi.web.controller.portal;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCategory;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCategoryService;

/**
 * 前台知识分类Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/portal/knowledge/category")
public class PortalKnowledgeCategoryController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeCategoryService antiFraudKnowledgeCategoryService;

    /**
     * 获取分类列表
     */
    @GetMapping("/list")
    public AjaxResult list()
    {
        AntiFraudKnowledgeCategory category = new AntiFraudKnowledgeCategory();
        List<AntiFraudKnowledgeCategory> list = antiFraudKnowledgeCategoryService.selectAntiFraudKnowledgeCategoryList(category);
        return success(list);
    }

    /**
     * 获取分类树
     */
    @GetMapping("/tree")
    public AjaxResult tree()
    {
        AntiFraudKnowledgeCategory category = new AntiFraudKnowledgeCategory();
        List<AntiFraudKnowledgeCategory> list = antiFraudKnowledgeCategoryService.selectAntiFraudKnowledgeCategoryList(category);
        return success(list);
    }
}

