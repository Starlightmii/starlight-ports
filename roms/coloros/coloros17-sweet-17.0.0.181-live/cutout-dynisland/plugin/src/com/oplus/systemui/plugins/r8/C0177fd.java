package com.oplus.systemui.plugins.r8;

import kotlin.Unit;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0177fd extends AbstractC0149ed {
    public final C0261id f;
    public final C0205gd g;
    public final C0504r6 h;
    public final Object i;

    public C0177fd(C0261id c0261id, C0205gd c0205gd, C0504r6 c0504r6, Object obj) {
        this.f = c0261id;
        this.g = c0205gd;
        this.h = c0504r6;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        j((Throwable) obj);
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0149ed
    public final void j(Throwable th) {
        C0504r6 c0504r6 = this.h;
        C0261id c0261id = this.f;
        c0261id.getClass();
        C0504r6 c0504r6H = C0261id.H(c0504r6);
        C0205gd c0205gd = this.g;
        Object obj = this.i;
        if (c0504r6H != null) {
            while (Zc.a(c0504r6H.f, new C0177fd(c0261id, c0205gd, c0504r6H, obj), 1) == Zg.b) {
                c0504r6H = C0261id.H(c0504r6H);
                if (c0504r6H == null) {
                }
            }
            return;
        }
        c0261id.k(c0261id.t(c0205gd, obj));
    }
}
