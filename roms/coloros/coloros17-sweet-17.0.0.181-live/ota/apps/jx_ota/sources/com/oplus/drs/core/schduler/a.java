package com.oplus.drs.core.schduler;

import android.content.Context;
import com.oplus.drs.base.util.Consumer;
import com.oplus.drs.core.upload.upload.l;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7523a;

    @Override // com.oplus.drs.base.util.Consumer
    public final void accept(Object obj) {
        switch (this.f7523a) {
            case 0:
                l.e((Context) obj).j();
                break;
            default:
                l.e((Context) obj).i();
                break;
        }
    }
}
