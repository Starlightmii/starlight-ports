package com.heytap.log.core;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public LoganModel$Action a;
    public l b;

    public final boolean a() {
        l lVar;
        LoganModel$Action loganModel$Action = this.a;
        if (loganModel$Action != null) {
            return !(loganModel$Action != LoganModel$Action.b || (lVar = this.b) == null || TextUtils.isEmpty(lVar.c)) || this.a == LoganModel$Action.d;
        }
        return false;
    }
}
