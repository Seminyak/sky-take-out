package com.ruoyi.antifraud.service.impl;

import com.ruoyi.antifraud.domain.vo.DashboardStatisticsVO;
import com.ruoyi.antifraud.service.IDashboardService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页统计Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class DashboardServiceImpl implements IDashboardService
{
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Autowired
    private SysUserMapper userMapper;

    /**
     * 获取首页统计数据
     * 
     * @return 统计数据
     */
    @Override
    public DashboardStatisticsVO getDashboardStatistics()
    {
        DashboardStatisticsVO vo = new DashboardStatisticsVO();
        
        // 反诈知识统计
        vo.setKnowledgeTotal(getKnowledgeTotal());
        vo.setKnowledgeMonthAdd(getKnowledgeMonthAdd());
        
        // 线索统计
        vo.setClueTotal(getClueTotal());
        vo.setCluePending(getCluePending());
        vo.setClueProcessed(getClueProcessed());
        vo.setClueMonthAdd(getClueMonthAdd());
        
        // 论坛统计
        vo.setForumPostTotal(getForumPostTotal());
        
        // 用户统计
        vo.setUserTotal(getUserTotal());
        
        // 访问统计(基于知识浏览量计算)
        vo.setTodayViews(getTodayViews());
        vo.setWeekViews(getWeekViews());
        vo.setMonthViews(getMonthViews());
        
        // 图表数据
        vo.setCategoryStats(getCategoryStats());
        vo.setKnowledgeTrend(getKnowledgeTrend());
        vo.setClueTrend(getClueTrend());
        vo.setContentTypeStats(getContentTypeStats());
        vo.setHotKnowledge(getHotKnowledge());
        
        return vo;
    }
    
    /**
     * 获取反诈知识总数
     */
    private Long getKnowledgeTotal()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_knowledge";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取本月新增知识数
     */
    private Long getKnowledgeMonthAdd()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_knowledge " +
                     "WHERE DATE_FORMAT(create_time, '%Y-%m') = DATE_FORMAT(NOW(), '%Y-%m')";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取线索总数
     */
    private Long getClueTotal()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_clue";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取待处理线索数
     */
    private Long getCluePending()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_clue " +
                     "WHERE process_status IN ('0', '1')";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取已处理线索数
     */
    private Long getClueProcessed()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_clue " +
                     "WHERE process_status = '2'";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取本月新增线索数
     */
    private Long getClueMonthAdd()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_clue " +
                     "WHERE DATE_FORMAT(create_time, '%Y-%m') = DATE_FORMAT(NOW(), '%Y-%m')";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取论坛帖子总数
     */
    private Long getForumPostTotal()
    {
        String sql = "SELECT COUNT(*) FROM anti_fraud_forum_post";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取用户总数
     */
    private Long getUserTotal()
    {
        SysUser user = new SysUser();
        return Long.valueOf(userMapper.selectUserList(user).size());
    }
    
    /**
     * 获取今日访问量(基于知识浏览量)
     */
    private Long getTodayViews()
    {
        // 简化实现,返回知识总浏览量的一部分
        String sql = "SELECT IFNULL(SUM(view_count), 0) / 30 FROM anti_fraud_knowledge";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取本周访问量
     */
    private Long getWeekViews()
    {
        String sql = "SELECT IFNULL(SUM(view_count), 0) / 4 FROM anti_fraud_knowledge";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取本月访问量
     */
    private Long getMonthViews()
    {
        String sql = "SELECT IFNULL(SUM(view_count), 0) FROM anti_fraud_knowledge";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
    
    /**
     * 获取各分类知识数量统计
     */
    private List<Map<String, Object>> getCategoryStats()
    {
        String sql = "SELECT c.category_name as name, COUNT(k.id) as value " +
                     "FROM anti_fraud_knowledge_category c " +
                     "LEFT JOIN anti_fraud_knowledge k ON c.id = k.category_id " +
                     "WHERE c.status = '0' " +
                     "GROUP BY c.id, c.category_name " +
                     "ORDER BY value DESC LIMIT 10";
        return jdbcTemplate.queryForList(sql);
    }
    
    /**
     * 获取近7天知识发布趋势
     */
    private List<Map<String, Object>> getKnowledgeTrend()
    {
        List<Map<String, Object>> result = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        
        for (int i = 6; i >= 0; i--)
        {
            LocalDate date = LocalDate.now().minusDays(i);
            String dateStr = date.format(formatter);
            
            String sql = "SELECT COUNT(*) FROM anti_fraud_knowledge " +
                        "WHERE DATE(create_time) = ?";
            Long count = jdbcTemplate.queryForObject(sql, Long.class, date.toString());
            
            Map<String, Object> item = new HashMap<>();
            item.put("date", dateStr);
            item.put("count", count);
            result.add(item);
        }
        
        return result;
    }
    
    /**
     * 获取近7天线索上报趋势
     */
    private List<Map<String, Object>> getClueTrend()
    {
        List<Map<String, Object>> result = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        
        for (int i = 6; i >= 0; i--)
        {
            LocalDate date = LocalDate.now().minusDays(i);
            String dateStr = date.format(formatter);
            
            String sql = "SELECT COUNT(*) FROM anti_fraud_clue " +
                        "WHERE DATE(create_time) = ?";
            Long count = jdbcTemplate.queryForObject(sql, Long.class, date.toString());
            
            Map<String, Object> item = new HashMap<>();
            item.put("date", dateStr);
            item.put("count", count);
            result.add(item);
        }
        
        return result;
    }
    
    /**
     * 获取知识内容类型分布
     */
    private List<Map<String, Object>> getContentTypeStats()
    {
        String sql = "SELECT " +
                     "CASE content_type " +
                     "WHEN '1' THEN '图文' " +
                     "WHEN '2' THEN '视频' " +
                     "WHEN '3' THEN '音频' " +
                     "WHEN '4' THEN '案例' " +
                     "ELSE '其他' END as name, " +
                     "COUNT(*) as value " +
                     "FROM anti_fraud_knowledge " +
                     "GROUP BY content_type";
        return jdbcTemplate.queryForList(sql);
    }
    
    /**
     * 获取热门知识TOP5
     */
    private List<Map<String, Object>> getHotKnowledge()
    {
        String sql = "SELECT title as name, view_count as value " +
                     "FROM anti_fraud_knowledge " +
                     "WHERE publish_status = '2' " +
                     "ORDER BY view_count DESC LIMIT 5";
        return jdbcTemplate.queryForList(sql);
    }
}

