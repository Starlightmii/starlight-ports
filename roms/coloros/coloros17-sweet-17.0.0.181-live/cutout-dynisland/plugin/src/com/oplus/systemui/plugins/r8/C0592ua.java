package com.oplus.systemui.plugins.r8;

import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0592ua extends C0379mk {
    public final HashMap f = new HashMap();

    @Override // com.oplus.systemui.plugins.r8.C0379mk
    public final C0295jk a(Object obj) {
        return (C0295jk) this.f.get(obj);
    }

    @Override // com.oplus.systemui.plugins.r8.C0379mk
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f.remove(obj);
        return objB;
    }
}
