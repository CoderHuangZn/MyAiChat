package com.zn.ai.entity.cmd;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryAppointmentCmd {

    private Integer id;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 身份证号
     */
    private String idCardNumber;

    /**
     * 科室
     */
    private String department;

    /**
     * 预约日期
     */
    private String appointDate;

    /**
     * 预约时间
     */
    private String appointTime;

    /**
     * 预约医生
     */
    private String doctorName;

}
