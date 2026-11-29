package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f4486b;

    public /* synthetic */ v(Fragment fragment, int i7) {
        this.f4485a = i7;
        this.f4486b = fragment;
    }

    public final void a() {
        switch (this.f4485a) {
            case 0:
                ((w) this.f4486b).f4505u.setEnabled(false);
                break;
            default:
                Iterator it = ((x) this.f4486b).f4435a.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).a();
                }
                break;
        }
    }

    public final void b(Object obj) {
        switch (this.f4485a) {
            case 0:
                w wVar = (w) this.f4486b;
                wVar.o();
                wVar.f4505u.setEnabled(wVar.k().g());
                break;
            default:
                Iterator it = ((x) this.f4486b).f4435a.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).b(obj);
                }
                break;
        }
    }
}
