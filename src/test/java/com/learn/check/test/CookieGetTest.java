package com.learn.check.test;

import com.learn.check.utils.GetCookie;

import java.util.Map;

public class CookieGetTest {

    public static void main(String[] args) throws Exception {
        CookieGetTest test = new CookieGetTest();
        //test.testGetCookie();
    }

    public void testGetCookie() throws Exception {
        //Map<String, String> cookie = GetCookie.fromClassPath("cookie.properties");
//        Map<String, String> cookie = GetCookie.fromJarPath("cookie.txt");
//        for(Map.Entry<String, String> entry : cookie.entrySet()) {
//            System.out.println(entry.getKey() + ": " + entry.getValue());
//        }

        System.out.println(GetCookie.getJarDir());
    }
}
