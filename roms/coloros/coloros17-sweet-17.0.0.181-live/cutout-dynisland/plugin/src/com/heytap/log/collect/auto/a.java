package com.heytap.log.collect.auto;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ b c;

    public a(b bVar, Activity activity, String str) {
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                b bVar = this.c;
                b.a(bVar, true, bVar.b);
                break;
            default:
                b bVar2 = this.c;
                b.a(bVar2, false, bVar2.b);
                break;
        }
    }

    public a(b bVar) {
        this.c = bVar;
    }
}
