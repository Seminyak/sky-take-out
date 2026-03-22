package com.ruoyi.antifraud.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.antifraud.mapper.AntiFraudForumBoardMapper;
import com.ruoyi.antifraud.domain.AntiFraudForumBoard;
import com.ruoyi.antifraud.service.IAntiFraudForumBoardService;

/**
 * 论坛板块Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudForumBoardServiceImpl implements IAntiFraudForumBoardService 
{
    @Autowired
    private AntiFraudForumBoardMapper antiFraudForumBoardMapper;

    /**
     * 查询论坛板块
     * 
     * @param id 论坛板块主键
     * @return 论坛板块
     */
    @Override
    public AntiFraudForumBoard selectAntiFraudForumBoardById(Long id)
    {
        return antiFraudForumBoardMapper.selectAntiFraudForumBoardById(id);
    }

    /**
     * 查询论坛板块列表
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 论坛板块
     */
    @Override
    public List<AntiFraudForumBoard> selectAntiFraudForumBoardList(AntiFraudForumBoard antiFraudForumBoard)
    {
        return antiFraudForumBoardMapper.selectAntiFraudForumBoardList(antiFraudForumBoard);
    }

    /**
     * 新增论坛板块
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 结果
     */
    @Override
    public int insertAntiFraudForumBoard(AntiFraudForumBoard antiFraudForumBoard)
    {
        antiFraudForumBoard.setCreateTime(DateUtils.getNowDate());
        return antiFraudForumBoardMapper.insertAntiFraudForumBoard(antiFraudForumBoard);
    }

    /**
     * 修改论坛板块
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 结果
     */
    @Override
    public int updateAntiFraudForumBoard(AntiFraudForumBoard antiFraudForumBoard)
    {
        antiFraudForumBoard.setUpdateTime(DateUtils.getNowDate());
        return antiFraudForumBoardMapper.updateAntiFraudForumBoard(antiFraudForumBoard);
    }

    /**
     * 批量删除论坛板块
     * 
     * @param ids 需要删除的论坛板块主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudForumBoardByIds(Long[] ids)
    {
        return antiFraudForumBoardMapper.deleteAntiFraudForumBoardByIds(ids);
    }

    /**
     * 删除论坛板块信息
     * 
     * @param id 论坛板块主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudForumBoardById(Long id)
    {
        return antiFraudForumBoardMapper.deleteAntiFraudForumBoardById(id);
    }
}
