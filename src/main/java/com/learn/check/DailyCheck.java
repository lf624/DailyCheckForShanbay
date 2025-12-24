package com.learn.check;

import com.alibaba.fastjson2.JSONObject;
import com.learn.check.utils.GetCookie;
import com.learn.check.utils.HttpClientUtil;
import com.learn.check.utils.NotifyUtil;

import java.util.Map;

public class DailyCheck {
    public static final String CHECKIN = "https://apiv3.shanbay.com/uc/checkin";

    public static String checkStatus() throws Exception {
        Map<String, String> cookie = GetCookie.fromJarPath("cookie.txt");
        String json = HttpClientUtil.doGet(CHECKIN, cookie);
        JSONObject jsonObject = JSONObject.parseObject(json);
        String date = jsonObject.getString("date");
        String checkinDaysNum = jsonObject.getString("checkin_days_num");
        String status = jsonObject.getString("status");
        String msg = jsonObject.getString("msg");
        if(msg != null)
            throw new RuntimeException(msg);
        // FORBIDDEN_CHECKIN_ANY  NOT_YET_CHECKIN 未打卡
        // HAVE_CHECKIN 已打卡
        return status;
    }

    public static void main(String[] args) throws Exception {
        String status = "";
        try {
            status = checkStatus();
            if(status == null)
                throw new RuntimeException("checked status is null!");
        } catch (Exception e) {
            NotifyUtil.sendWxMessage(e.getMessage());
            NotifyUtil.sendMail("ShanbayDailCheck Exception", e.getMessage());
            throw new RuntimeException(e);
        }
        if(!"HAVE_CHECKIN".equals(status)) {
            NotifyUtil.sendWxMessage(status);
            NotifyUtil.sendMail(null, status);
        }
    }
}
