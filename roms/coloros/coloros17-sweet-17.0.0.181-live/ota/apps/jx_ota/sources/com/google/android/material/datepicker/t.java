package com.google.android.material.datepicker;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.u f5541b;

    public /* synthetic */ t(int i9, androidx.fragment.app.u uVar) {
        this.f5540a = i9;
        this.f5541b = uVar;
    }

    public final void a() {
        switch (this.f5540a) {
            case 0:
                ((u) this.f5541b).I0.setEnabled(false);
                break;
            default:
                Iterator it = ((v) this.f5541b).Y.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).a();
                }
                break;
        }
    }

    public final void b(Object obj) {
        switch (this.f5540a) {
            case 0:
                u uVar = (u) this.f5541b;
                uVar.h0();
                uVar.I0.setEnabled(uVar.d0().g());
                break;
            default:
                Iterator it = ((v) this.f5541b).Y.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).b(obj);
                }
                break;
        }
    }
}
