package com.zn.ai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zn.ai.entity.cmd.QueryAppointmentCmd;
import com.zn.ai.entity.cmd.SaveAppointmentCmd;
import com.zn.ai.entity.po.AppointmentInfo;

/**
 * 预约信息Service接口
 */
public interface AppointmentInfoService extends IService<AppointmentInfo> {

    /**
     * 根据查询条件获取预约信息
     *
     * @param cmd 查询条件
     * @return 预约信息，如果未找到返回null
     */
    AppointmentInfo getAppointmentInfo(QueryAppointmentCmd cmd);

    /**
     * 保存或更新预约信息
     *
     * @param cmd 保存参数
     * @return 是否保存成功
     */
    boolean saveOrUpdateAppointment(SaveAppointmentCmd cmd);

}