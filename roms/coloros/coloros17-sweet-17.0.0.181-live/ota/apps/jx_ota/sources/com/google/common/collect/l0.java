package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends u8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6412b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(Iterator it, int i9) {
        super(it);
        this.f6412b = i9;
    }

    @Override // com.google.common.collect.u8
    public final Object a(Object obj) {
        switch (this.f6412b) {
            case 0:
                return ((m8) obj).getValue();
            case 1:
                return ((Map.Entry) obj).getValue();
            case 2:
                return new v6((Map.Entry) obj);
            case 3:
                return ((z6) obj).getElement();
            default:
                return MutableClassToInstanceMap.access$100((Map.Entry) obj);
        }
    }
}
