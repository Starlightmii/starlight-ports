package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0665x extends AbstractC0324kl {
    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void E(C0693y c0693y, C0693y c0693y2) {
        c0693y.b = c0693y2;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final void F(C0693y c0693y, Thread thread) {
        c0693y.a = thread;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean i(AbstractFutureC0721z abstractFutureC0721z, C0609v c0609v) {
        C0609v c0609v2 = C0609v.b;
        synchronized (abstractFutureC0721z) {
            try {
                if (abstractFutureC0721z.c != c0609v) {
                    return false;
                }
                abstractFutureC0721z.c = c0609v2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean j(AbstractFutureC0721z abstractFutureC0721z, Object obj, Object obj2) {
        synchronized (abstractFutureC0721z) {
            try {
                if (abstractFutureC0721z.b != obj) {
                    return false;
                }
                abstractFutureC0721z.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0324kl
    public final boolean k(AbstractFutureC0721z abstractFutureC0721z, C0693y c0693y, C0693y c0693y2) {
        synchronized (abstractFutureC0721z) {
            try {
                if (abstractFutureC0721z.d != c0693y) {
                    return false;
                }
                abstractFutureC0721z.d = c0693y2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
