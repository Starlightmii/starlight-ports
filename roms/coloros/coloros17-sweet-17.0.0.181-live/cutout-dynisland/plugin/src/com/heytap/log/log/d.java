package com.heytap.log.log;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public String a;
    public byte b;
    public String c;
    public com.heytap.log.collect.c d;
    public int e;
    public int f = 0;
    public boolean i = false;
    public String g = Thread.currentThread().getName();
    public long h = Process.myTid();

    public d(byte b, String str, String str2) {
        this.a = str;
        this.b = b;
        this.c = str2;
    }

    public final String toString() {
        return "LogBean{tag='" + this.a + "', level=" + ((int) this.b) + ", log='" + this.c + "', showConsole=false, event=" + this.d + ", logType=" + this.e + ", mark=" + this.f + ", threadName='" + this.g + "', threadLog=" + this.h + ", keyFlag=" + this.i + '}';
    }
}
