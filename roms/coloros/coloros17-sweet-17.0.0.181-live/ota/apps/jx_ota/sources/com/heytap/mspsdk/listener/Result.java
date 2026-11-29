package com.heytap.mspsdk.listener;

import androidx.view.e;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Result {
    private int code;
    private HashMap<String, String> item;
    private String message;

    public int getCode() {
        return this.code;
    }

    public HashMap<String, String> getItem() {
        return this.item;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(int i9) {
        this.code = i9;
    }

    public void setItem(HashMap<String, String> map) {
        this.item = map;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Result{code='");
        sb2.append(this.code);
        sb2.append("', message='");
        sb2.append(this.message);
        sb2.append("', item='");
        HashMap<String, String> map = this.item;
        return e.p(sb2, map != null ? map.toString() : null, "'}");
    }
}
