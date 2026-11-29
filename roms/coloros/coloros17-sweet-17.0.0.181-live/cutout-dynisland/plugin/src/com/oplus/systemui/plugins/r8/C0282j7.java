package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0282j7 extends kotlinx.coroutines.channels.a {
    public final BufferOverflow m;

    public C0282j7(int i, BufferOverflow bufferOverflow) {
        super(i);
        this.m = bufferOverflow;
        if (bufferOverflow != BufferOverflow.b) {
            if (i < 1) {
                throw new IllegalArgumentException(com.heytap.log.a.e(i, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(kotlinx.coroutines.channels.a.class).getSimpleName() + " instead").toString());
        }
    }

    public final Object J(Object obj, boolean z) {
        C0309k6 c0309k6;
        if (this.m == BufferOverflow.d) {
            Object objG = super.g(obj);
            return (!(objG instanceof C0254i6) || (objG instanceof C0226h6)) ? objG : Unit.a;
        }
        InterfaceC0152eg interfaceC0152eg = AbstractC0474q3.d;
        C0309k6 c0309k7 = (C0309k6) kotlinx.coroutines.channels.a.h.get(this);
        while (true) {
            long andIncrement = kotlinx.coroutines.channels.a.d.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zV = this.v(andIncrement, false);
            int i = AbstractC0474q3.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (c0309k7.d != j3) {
                C0309k6 c0309k6A = kotlinx.coroutines.channels.a.a(this, j3, c0309k7);
                if (c0309k6A != null) {
                    c0309k6 = c0309k6A;
                } else if (zV) {
                    return new C0226h6(this.s());
                }
            } else {
                c0309k6 = c0309k7;
            }
            int iJ = kotlinx.coroutines.channels.a.j(this, c0309k6, i2, obj, j, interfaceC0152eg, zV);
            c0309k7 = c0309k6;
            if (iJ == 0) {
                c0309k7.a();
                return Unit.a;
            }
            if (iJ == 1) {
                return Unit.a;
            }
            if (iJ == 2) {
                if (zV) {
                    c0309k7.h();
                    return new C0226h6(this.s());
                }
                Eq eq = interfaceC0152eg instanceof Eq ? (Eq) interfaceC0152eg : null;
                if (eq != null) {
                    eq.a(c0309k7, i2 + i);
                }
                this.o((c0309k7.d * j2) + ((long) i2));
                return Unit.a;
            }
            if (iJ == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iJ == 4) {
                if (j < kotlinx.coroutines.channels.a.e.get(this)) {
                    c0309k7.a();
                }
                return new C0226h6(this.s());
            }
            if (iJ == 5) {
                c0309k7.a();
            }
            this = this;
            obj = obj;
        }
    }

    @Override // kotlinx.coroutines.channels.a, com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public final Object g(Object obj) {
        return J(obj, false);
    }

    @Override // kotlinx.coroutines.channels.a, com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public final Object h(Object obj, Continuation continuation) throws Throwable {
        if (J(obj, true) instanceof C0226h6) {
            throw s();
        }
        return Unit.a;
    }

    @Override // kotlinx.coroutines.channels.a
    public final boolean x() {
        return this.m == BufferOverflow.c;
    }
}
