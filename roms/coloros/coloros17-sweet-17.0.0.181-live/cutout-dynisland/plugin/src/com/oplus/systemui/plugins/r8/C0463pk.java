package com.oplus.systemui.plugins.r8;

import com.oplus.vfxsdk.naive.coe.engine.NativeObject;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0463pk {
    public final ArrayList a = new ArrayList();
    public final Object b = new Object();
    public final ThreadLocal c = new ThreadLocal();

    public final void a() {
        synchronized (this.b) {
            try {
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((NativeObject) obj).release();
                }
                this.a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
