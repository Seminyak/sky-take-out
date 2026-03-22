package com.ruoyi.antifraud.mapper;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudForumBoard;

/**
 * 论坛板块Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudForumBoardMapper 
{
    /**
     * 查询论坛板块
     * 
     * @param id 论坛板块主键
     * @return 论坛板块
     */
    public AntiFraudForumBoard selectAntiFraudForumBoardById(Long id);

    /**
     * 查询论坛板块列表
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 论坛板块集合
     */
    public List<AntiFraudForumBoard> selectAntiFraudForumBoardList(AntiFraudForumBoard antiFraudForumBoard);

    /**
     * 新增论坛板块
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 结果
     */
    public int insertAntiFraudForumBoard(AntiFraudForumBoard antiFraudForumBoard);

    /**
     * 修改论坛板块
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 结果
     */
    public int updateAntiFraudForumBoard(AntiFraudForumBoard antiFraudForumBoard);

    /**
     * 删除论坛板块
     * 
     * @param id 论坛板块主键
     * @return 结果
     */
    public int deleteAntiFraudForumBoardById(Long id);

    /**
     * 批量删除论坛板块
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudForumBoardByIds(Long[] ids);
}
