package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h4 extends u8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6375b;
    public final /* synthetic */ com.google.common.base.o c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h4(Iterator it, com.google.common.base.o oVar, int i9) {
        super(it);
        this.f6375b = i9;
        this.c = oVar;
    }

    @Override // com.google.common.collect.u8
    public final Object a(Object obj) {
        switch (this.f6375b) {
            case 0:
                return this.c.apply(obj);
            default:
                return new AbstractMap.SimpleImmutableEntry(obj, this.c.apply(obj));
        }
    }
}
