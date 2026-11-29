package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0122dd extends C0261id {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122dd() {
        C0261id c0261idI;
        super(true);
        boolean z = true;
        C(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0261id.c;
        InterfaceC0477q6 interfaceC0477q6 = (InterfaceC0477q6) atomicReferenceFieldUpdater.get(this);
        C0504r6 c0504r6 = interfaceC0477q6 instanceof C0504r6 ? (C0504r6) interfaceC0477q6 : null;
        if (c0504r6 == null || (c0261idI = c0504r6.i()) == null) {
            z = false;
            break;
        }
        while (!c0261idI.w()) {
            InterfaceC0477q6 interfaceC0477q7 = (InterfaceC0477q6) atomicReferenceFieldUpdater.get(c0261idI);
            C0504r6 c0504r7 = interfaceC0477q7 instanceof C0504r6 ? (C0504r6) interfaceC0477q7 : null;
            if (c0504r7 == null || (c0261idI = c0504r7.i()) == null) {
                z = false;
                break;
            }
        }
        this.d = z;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final boolean w() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final boolean x() {
        return true;
    }
}
