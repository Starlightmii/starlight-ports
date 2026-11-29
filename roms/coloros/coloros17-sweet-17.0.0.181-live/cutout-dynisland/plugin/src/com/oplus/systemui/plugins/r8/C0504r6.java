package com.oplus.systemui.plugins.r8;

import java.lang.reflect.InvocationTargetException;
import kotlin.Unit;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0504r6 extends AbstractC0094cd implements InterfaceC0477q6 {
    public final C0261id f;

    public C0504r6(C0261id c0261id) {
        this.f = c0261id;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0477q6
    public final boolean b(Throwable th) {
        return i().q(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException, InvocationTargetException {
        j((Throwable) obj);
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0149ed
    public final void j(Throwable th) throws IllegalAccessException, InvocationTargetException {
        this.f.m(i());
    }
}
