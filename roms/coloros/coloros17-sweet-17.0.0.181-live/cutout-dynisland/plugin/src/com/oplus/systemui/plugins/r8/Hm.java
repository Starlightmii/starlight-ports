package com.oplus.systemui.plugins.r8;

import com.oplus.utrace.hlog.HLogUploaderTaskKt;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class Hm {
    public String a;
    public long b;

    public final void a() {
        if (this.b == 0) {
            this.b = AbstractC0656wi.a.f("AppExitTime", 0L);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < HLogUploaderTaskKt.DELAY_UPLOAD) {
            this.a = AbstractC0656wi.a.g("AppSessionId", "");
            return;
        }
        String string = UUID.randomUUID().toString();
        this.a = string;
        AbstractC0656wi.a.i("AppSessionId", string);
    }
}
