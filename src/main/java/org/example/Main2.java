package org.example;

import org.example.utils.LogUtil;

public class Main2 {
    public static void main(String[] args) {
        LogUtil log = new LogUtil();
        String retStr = log.formatStr("title: %s, content: %s", "Hello, World!", "This is a log message.");

        System.out.println(retStr);
    }
}