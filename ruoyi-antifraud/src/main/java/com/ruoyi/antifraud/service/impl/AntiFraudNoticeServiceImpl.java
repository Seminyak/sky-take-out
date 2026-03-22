package com.ruoyi.antifraud.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.antifraud.mapper.AntiFraudNoticeMapper;
import com.ruoyi.antifraud.domain.AntiFraudNotice;
import com.ruoyi.antifraud.service.IAntiFraudNoticeService;

/**
 * 社区公告Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudNoticeServiceImpl implements IAntiFraudNoticeService 
{
    @Autowired
    private AntiFraudNoticeMapper antiFraudNoticeMapper;

    @Override
    public AntiFraudNotice selectAntiFraudNoticeById(Long id)
    {
        return antiFraudNoticeMapper.selectAntiFraudNoticeById(id);
    }

    @Override
    public List<AntiFraudNotice> selectAntiFraudNoticeList(AntiFraudNotice antiFraudNotice)
    {
        return antiFraudNoticeMapper.selectAntiFraudNoticeList(antiFraudNotice);
    }

    @Override
    public List<AntiFraudNotice> selectPublishedNoticeList(AntiFraudNotice antiFraudNotice)
    {
        return antiFraudNoticeMapper.selectPublishedNoticeList(antiFraudNotice);
    }

    @Override
    public List<AntiFraudNotice> selectLatestNotices(int limit)
    {
        return antiFraudNoticeMapper.selectLatestNotices(limit);
    }

    @Override
    public List<AntiFraudNotice> selectTopNotices()
    {
        return antiFraudNoticeMapper.selectTopNotices();
    }

    @Override
    public int insertAntiFraudNotice(AntiFraudNotice antiFraudNotice)
    {
        antiFraudNotice.setCreateTime(DateUtils.getNowDate());
        return antiFraudNoticeMapper.insertAntiFraudNotice(antiFraudNotice);
    }

    @Override
    public int updateAntiFraudNotice(AntiFraudNotice antiFraudNotice)
    {
        antiFraudNotice.setUpdateTime(DateUtils.getNowDate());
        return antiFraudNoticeMapper.updateAntiFraudNotice(antiFraudNotice);
    }

    @Override
    public int deleteAntiFraudNoticeByIds(Long[] ids)
    {
        return antiFraudNoticeMapper.deleteAntiFraudNoticeByIds(ids);
    }

    @Override
    public int deleteAntiFraudNoticeById(Long id)
    {
        return antiFraudNoticeMapper.deleteAntiFraudNoticeById(id);
    }

    @Override
    public int publishNotice(Long id)
    {
        return antiFraudNoticeMapper.publishNotice(id);
    }

    @Override
    public int topNotice(Long id, String isTop)
    {
        return antiFraudNoticeMapper.topNotice(id, isTop);
    }
}
