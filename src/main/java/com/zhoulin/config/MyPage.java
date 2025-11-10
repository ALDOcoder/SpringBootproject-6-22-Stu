package com.zhoulin.config;

import lombok.Data;

import java.util.HashMap;

@Data
public class MyPage {
    //当前页码,默认第一页
    private int curentPageNo = 1;
    //总页数
    private int totalCount;
    //页面容量
    private int pageSize = 5;
    //上一页
    private int upPageNo;
    //下一页
    private int nextPageNo;
    //要前往的页码,默认0
    private int toPageNo = 0;
    private HashMap  hashMap;
    //设置当前页码
    public void setCurentPageNo(int curentPageNo) {
        if (curentPageNo != 1) {
            this.upPageNo = curentPageNo - 1;
        }
        this.nextPageNo = curentPageNo + 1;

        this.curentPageNo = curentPageNo;
    }
    public void setTotalCount(int totalCount) {
        if (totalCount % pageSize > 0) {
            this.totalCount = (totalCount / pageSize) + 1;
        } else {
            this.totalCount = totalCount / pageSize;
        }

    }
}
