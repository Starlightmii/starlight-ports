package com.heytap.log.core;

/* JADX INFO: loaded from: classes.dex */
public interface g {
    void logan_clean();

    void logan_debug(boolean z);

    void logan_flush();

    void logan_init(String str, String str2, int i, String str3, String str4, int i2);

    void logan_open(String str);

    void logan_write(int i, String str, long j, String str2, long j2);

    void setOnLoganProtocolStatus(j jVar);
}
