package com.google.android.material.datepicker;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f4481b;

    public /* synthetic */ t(w wVar, int i7) {
        this.f4480a = i7;
        this.f4481b = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4480a) {
            case 0:
                w wVar = this.f4481b;
                Iterator it = wVar.f4487a.iterator();
                if (!it.hasNext()) {
                    wVar.j(false, false, false);
                    return;
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    wVar.k().getClass();
                    throw null;
                }
            case 1:
                w wVar2 = this.f4481b;
                Iterator it2 = wVar2.f4488b.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                wVar2.j(false, false, false);
                return;
            default:
                w wVar3 = this.f4481b;
                wVar3.f4505u.setEnabled(wVar3.k().g());
                wVar3.f4503s.toggle();
                wVar3.p(wVar3.f4503s);
                wVar3.n();
                return;
        }
    }
}
