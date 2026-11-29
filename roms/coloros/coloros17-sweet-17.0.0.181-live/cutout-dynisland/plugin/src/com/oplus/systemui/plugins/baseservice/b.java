package com.oplus.systemui.plugins.baseservice;

import android.content.Context;
import android.content.res.Configuration;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final com.heytap.log.core.bean.c j = new com.heytap.log.core.bean.c(14);
    public static volatile b k;
    public int b;
    public float c;
    public final int d;
    public final boolean e;
    public int f;
    public int h;
    public Locale i;
    public final ArrayList a = new ArrayList();
    public int g = -1;

    public b(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int i = configuration.uiMode;
        this.e = (i & 15) == 3;
        this.d = i & 48;
        this.i = configuration.getLocales().get(0);
    }

    public final void a(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.a) {
            try {
                if (!this.a.contains(listener)) {
                    this.a.add(listener);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.a) {
            this.a.remove(listener);
        }
    }
}
