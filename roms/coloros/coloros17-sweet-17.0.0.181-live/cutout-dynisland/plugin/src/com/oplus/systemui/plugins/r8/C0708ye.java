package com.oplus.systemui.plugins.r8;

import com.google.gson.internal.LinkedTreeMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0708ye extends com.google.gson.internal.d {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0708ye(LinkedTreeMap linkedTreeMap, int i) {
        super(linkedTreeMap);
        this.f = i;
    }

    @Override // com.google.gson.internal.d, java.util.Iterator
    public Object next() {
        switch (this.f) {
            case 1:
                return a().g;
            default:
                return super.next();
        }
    }
}
