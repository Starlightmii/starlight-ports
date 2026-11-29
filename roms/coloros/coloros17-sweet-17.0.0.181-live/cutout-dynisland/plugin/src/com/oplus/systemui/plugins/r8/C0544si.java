package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.si, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0544si implements InterfaceC0516ri {
    public final /* synthetic */ int a;
    public final Object[] b;
    public int c;

    public C0544si(int i) {
        this.a = 0;
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.b = new Object[i];
    }

    public final Object a() {
        switch (this.a) {
            case 0:
                int i = this.c;
                if (i <= 0) {
                    return null;
                }
                int i2 = i - 1;
                Object[] objArr = this.b;
                Object obj = objArr[i2];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i2] = null;
                this.c--;
                return obj;
            default:
                int i3 = this.c;
                if (i3 <= 0) {
                    return null;
                }
                int i4 = i3 - 1;
                Object[] objArr2 = this.b;
                Object obj2 = objArr2[i4];
                objArr2[i4] = null;
                this.c = i3 - 1;
                return obj2;
        }
    }

    public void b(A2 a2) {
        int i = this.c;
        Object[] objArr = this.b;
        if (i < objArr.length) {
            objArr[i] = a2;
            this.c = i + 1;
        }
    }

    public boolean c(Object instance) {
        Object[] objArr;
        boolean z;
        Intrinsics.checkNotNullParameter(instance, "instance");
        int i = this.c;
        int i2 = 0;
        while (true) {
            objArr = this.b;
            if (i2 >= i) {
                z = false;
                break;
            }
            if (objArr[i2] == instance) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i3 = this.c;
        if (i3 >= objArr.length) {
            return false;
        }
        objArr[i3] = instance;
        this.c = i3 + 1;
        return true;
    }

    public C0544si() {
        this.a = 1;
        this.b = new Object[256];
    }
}
