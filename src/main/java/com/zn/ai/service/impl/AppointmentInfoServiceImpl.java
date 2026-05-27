package com.zn.ai.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zn.ai.entity.cmd.QueryAppointmentCmd;
import com.zn.ai.entity.cmd.SaveAppointmentCmd;
import com.zn.ai.entity.po.AppointmentInfo;
import com.zn.ai.mapper.AppointmentInfoMapper;
import com.zn.ai.service.AppointmentInfoService;
import org.springframework.stereotype.Service;

/**
 * 预约信息Service实现类
 */
@Service
public class AppointmentInfoServiceImpl extends ServiceImpl<AppointmentInfoMapper, AppointmentInfo>
        implements AppointmentInfoService {

    @Override
    public AppointmentInfo getAppointmentInfo(QueryAppointmentCmd cmd) {
        LambdaQueryWrapper<AppointmentInfo> queryWrapper = new LambdaQueryWrapper<>();

        // 根据查询条件构建查询，使用Lambda表达式避免硬编码列名
        if (StrUtil.isNotBlank(cmd.getUserName())) {
            queryWrapper.eq(AppointmentInfo::getUserName, cmd.getUserName());
        }
        if (StrUtil.isNotBlank(cmd.getIdCardNumber())) {
            queryWrapper.eq(AppointmentInfo::getIdCardNumber, cmd.getIdCardNumber());
        }
        if (StrUtil.isNotBlank(cmd.getDepartment())) {
            queryWrapper.eq(AppointmentInfo::getDepartment, cmd.getDepartment());
        }
        if (StrUtil.isNotBlank(cmd.getAppointDate())) {
            queryWrapper.eq(AppointmentInfo::getAppointDate, cmd.getAppointDate());
        }
        if (StrUtil.isNotBlank(cmd.getAppointTime())) {
            queryWrapper.eq(AppointmentInfo::getAppointTime, cmd.getAppointTime());
        }
        if (StrUtil.isNotBlank(cmd.getDoctorName())) {
            queryWrapper.eq(AppointmentInfo::getDoctorName, cmd.getDoctorName());
        }

        // 使用getOne方法，当查询到多个结果时抛出异常
        return getOne(queryWrapper, false);
    }

    @Override
    public boolean saveOrUpdateAppointment(SaveAppointmentCmd cmd) {
        AppointmentInfo appointmentInfo = BeanUtil.copyProperties(cmd, AppointmentInfo.class);
        // 调用saveOrUpdate方法，根据id是否存在判断是新增还是更新
        return saveOrUpdate(appointmentInfo);
    }

}