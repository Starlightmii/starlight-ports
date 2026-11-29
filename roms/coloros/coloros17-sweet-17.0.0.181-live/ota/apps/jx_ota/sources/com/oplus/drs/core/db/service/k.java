package com.oplus.drs.core.db.service;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7431b;

    public void a() {
        if (this.f7431b == 0) {
            this.f7431b = hb.a.f9617a.j("AppExitTime", 0L);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f7431b;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 30000) {
            this.f7430a = hb.a.f9617a.k("AppSessionId", "");
            return;
        }
        String string = UUID.randomUUID().toString();
        this.f7430a = string;
        hb.a.f9617a.p("AppSessionId", string);
    }
}
