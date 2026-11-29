package com.oplus.vfxsdk.naive.coe.engine;

/* JADX INFO: loaded from: classes2.dex */
public class Message {
    private String name;
    private Object[] values;

    public Message(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public Object getValue(int i) {
        Object[] objArr = this.values;
        if (objArr.length > i) {
            return objArr[i];
        }
        return null;
    }

    public Message(String str, Object... objArr) {
        this.name = str;
        this.values = objArr;
    }
}
