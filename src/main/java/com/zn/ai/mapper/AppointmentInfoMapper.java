package com.zn.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zn.ai.entity.po.AppointmentInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 预约信息Mapper接口
 *
 * @author Zn
 */
@Mapper
public interface AppointmentInfoMapper extends BaseMapper<AppointmentInfo> {
}