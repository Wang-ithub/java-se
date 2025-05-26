package com.ithiema.a01myfunction;

public class ToInt {
    public Integer toInt(String s) {
        return Integer.parseInt(s.split("-")[1]);
    }
}
