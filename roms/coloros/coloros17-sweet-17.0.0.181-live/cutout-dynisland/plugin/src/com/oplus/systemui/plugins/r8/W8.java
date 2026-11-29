package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class W8 extends AbstractC0149ed {
    public final /* synthetic */ int f;
    public final Object g;

    public /* synthetic */ W8(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f) {
            case 0:
                j((Throwable) obj);
                break;
            case 1:
                j((Throwable) obj);
                break;
            default:
                j((Throwable) obj);
                break;
        }
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0149ed
    public final void j(Throwable th) {
        switch (this.f) {
            case 0:
                ((V8) this.g).dispose();
                break;
            case 1:
                ((Function1) this.g).invoke(th);
                break;
            default:
                ((C5) this.g).resumeWith(Unit.a);
                break;
        }
    }
}
