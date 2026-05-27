package com.zn.ai.entity.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 预约实体类
 *
 * @author Zn
 */
@Getter
@Setter
@TableName("appointment_info")
public class AppointmentInfo {

    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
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

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

}