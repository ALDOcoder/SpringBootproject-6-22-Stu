package com.zhoulin.entity;

import lombok.Data;

/**
 * Stucourse的拓展类，对于查询结果的封装
 */
@Data
public class StucourseCustom extends Stucourse{

    private String tname;
    private String cname;
    private Integer sid;
    private String sname;
    private String classes;
    private String perssional;


}
