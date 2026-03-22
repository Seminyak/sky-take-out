package com.ruoyi.antifraud.domain.vo;

import java.util.List;
import java.util.Map;

/**
 * 首页统计数据VO
 * 
 * @author ruoyi
 */
public class DashboardStatisticsVO
{
    /** 反诈知识总数 */
    private Long knowledgeTotal;
    
    /** 本月新增知识数 */
    private Long knowledgeMonthAdd;
    
    /** 线索总数 */
    private Long clueTotal;
    
    /** 待处理线索数 */
    private Long cluePending;
    
    /** 已处理线索数 */
    private Long clueProcessed;
    
    /** 本月新增线索数 */
    private Long clueMonthAdd;
    
    /** 论坛帖子总数 */
    private Long forumPostTotal;
    
    /** 用户总数 */
    private Long userTotal;
    
    /** 今日访问量 */
    private Long todayViews;
    
    /** 本周访问量 */
    private Long weekViews;
    
    /** 本月访问量 */
    private Long monthViews;
    
    /** 各分类知识数量统计 */
    private List<Map<String, Object>> categoryStats;
    
    /** 近7天知识发布趋势 */
    private List<Map<String, Object>> knowledgeTrend;
    
    /** 近7天线索上报趋势 */
    private List<Map<String, Object>> clueTrend;
    
    /** 知识内容类型分布 */
    private List<Map<String, Object>> contentTypeStats;
    
    /** 热门知识TOP5 */
    private List<Map<String, Object>> hotKnowledge;

    public Long getKnowledgeTotal()
    {
        return knowledgeTotal;
    }

    public void setKnowledgeTotal(Long knowledgeTotal)
    {
        this.knowledgeTotal = knowledgeTotal;
    }

    public Long getKnowledgeMonthAdd()
    {
        return knowledgeMonthAdd;
    }

    public void setKnowledgeMonthAdd(Long knowledgeMonthAdd)
    {
        this.knowledgeMonthAdd = knowledgeMonthAdd;
    }

    public Long getClueTotal()
    {
        return clueTotal;
    }

    public void setClueTotal(Long clueTotal)
    {
        this.clueTotal = clueTotal;
    }

    public Long getCluePending()
    {
        return cluePending;
    }

    public void setCluePending(Long cluePending)
    {
        this.cluePending = cluePending;
    }

    public Long getClueProcessed()
    {
        return clueProcessed;
    }

    public void setClueProcessed(Long clueProcessed)
    {
        this.clueProcessed = clueProcessed;
    }

    public Long getClueMonthAdd()
    {
        return clueMonthAdd;
    }

    public void setClueMonthAdd(Long clueMonthAdd)
    {
        this.clueMonthAdd = clueMonthAdd;
    }

    public Long getForumPostTotal()
    {
        return forumPostTotal;
    }

    public void setForumPostTotal(Long forumPostTotal)
    {
        this.forumPostTotal = forumPostTotal;
    }

    public Long getUserTotal()
    {
        return userTotal;
    }

    public void setUserTotal(Long userTotal)
    {
        this.userTotal = userTotal;
    }

    public Long getTodayViews()
    {
        return todayViews;
    }

    public void setTodayViews(Long todayViews)
    {
        this.todayViews = todayViews;
    }

    public Long getWeekViews()
    {
        return weekViews;
    }

    public void setWeekViews(Long weekViews)
    {
        this.weekViews = weekViews;
    }

    public Long getMonthViews()
    {
        return monthViews;
    }

    public void setMonthViews(Long monthViews)
    {
        this.monthViews = monthViews;
    }

    public List<Map<String, Object>> getCategoryStats()
    {
        return categoryStats;
    }

    public void setCategoryStats(List<Map<String, Object>> categoryStats)
    {
        this.categoryStats = categoryStats;
    }

    public List<Map<String, Object>> getKnowledgeTrend()
    {
        return knowledgeTrend;
    }

    public void setKnowledgeTrend(List<Map<String, Object>> knowledgeTrend)
    {
        this.knowledgeTrend = knowledgeTrend;
    }

    public List<Map<String, Object>> getClueTrend()
    {
        return clueTrend;
    }

    public void setClueTrend(List<Map<String, Object>> clueTrend)
    {
        this.clueTrend = clueTrend;
    }

    public List<Map<String, Object>> getContentTypeStats()
    {
        return contentTypeStats;
    }

    public void setContentTypeStats(List<Map<String, Object>> contentTypeStats)
    {
        this.contentTypeStats = contentTypeStats;
    }

    public List<Map<String, Object>> getHotKnowledge()
    {
        return hotKnowledge;
    }

    public void setHotKnowledge(List<Map<String, Object>> hotKnowledge)
    {
        this.hotKnowledge = hotKnowledge;
    }
}

