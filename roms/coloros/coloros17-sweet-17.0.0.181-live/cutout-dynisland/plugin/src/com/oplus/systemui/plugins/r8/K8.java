package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class K8 {
    public boolean a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public Object h;

    public K8(Context context) {
        this.b = new B2(1);
        this.c = new B2(1);
        this.a = false;
        this.f = null;
        C0560t6 c0560t6 = new C0560t6();
        c0560t6.d = new ChoreographerFrameCallbackC0532s6(0, c0560t6);
        c0560t6.b = false;
        c0560t6.c = Choreographer.getInstance();
        this.f = c0560t6;
        c0560t6.e = this;
        float f = (context.getResources().getDisplayMetrics().density * 55.0f) + 0.5f;
        AbstractC0423o8.Y0 = f;
        AbstractC0423o8.X0 = 0.1f / f;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            AbstractC0423o8.W0 = 1.0f / defaultDisplay.getRefreshRate();
        }
        this.g = new C0435ok();
        this.h = a(new defpackage.c(), 0, 5, 0.0f, 0.0f, "Ground");
    }

    public static void d(Ka ka) {
        HashMap map = ka.e;
        if (map == null) {
            return;
        }
        for (Oa oa : map.values()) {
            if (oa != null) {
                oa.c = ka.g.g.b * 1.0f;
            }
        }
    }

    public C0390n3 a(defpackage.c cVar, int i, int i2, float f, float f2, String str) {
        C0435ok c0435ok = (C0435ok) this.g;
        c0435ok.getClass();
        C0390n3 c0390n3 = new C0390n3(cVar, i, i2, f, f2);
        c0390n3.x = str;
        c0390n3.j = (C0390n3) c0435ok.d;
        c0435ok.d = c0390n3;
        c0435ok.b++;
        return c0390n3;
    }

    public FileInputStream b(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((Li) this.c).b();
            return null;
        }
    }

    public void c(int i, Serializable serializable) {
        ((Executor) this.b).execute(new com.oplus.systemui.livealert.seedling.source.f(this, i, serializable));
    }

    public K8(AssetManager assetManager, Executor executor, Li li, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = li;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 34 && (i == 33 || i == 34)) {
            bArr = AbstractC0423o8.L0;
        }
        this.d = bArr;
    }
}
