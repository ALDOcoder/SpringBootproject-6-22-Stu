package com.zhoulin.config;

import lombok.Data;

@Data
public class Result {

    private Object data;
    private  String msg;
    private int code;
    private  Long total;
    public static Result fail( String msg){
        return result(400,msg, 0L,  null);
    }
    public static Result fail( ){
        return result(400,"失败", 0L,  null);
    }
    public static Result sucessful(){
        return result(200,"成功", 0L,  null);
    }
    public static Result sucessful(Object data){
        return result(200,"成功", 0L,  data);
    }
    public static Result sucessful(Object data,  Long total){
        return result(200,"成功", total,  data);
    }
    private static  Result result(int code, String msg, Long  total, Object data){
        Result res = new Result();
        res.setCode(code);
        res.setMsg(msg);
        res.setTotal(total);
        res.setData(data);
        return res;
    }


    public static Result successful( Object data,String msg){
        return result(200, msg, 0L, data);
    }
}
