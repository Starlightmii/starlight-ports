package com.oplus.systemui.plugins.r8;

import android.database.DataSetObserver;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0283j8 extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0283j8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.a) {
            case 0:
                Tm tm = (Tm) this.b;
                tm.b = true;
                tm.notifyDataSetChanged();
                break;
            default:
                Je je = (Je) this.b;
                if (je.z.isShowing()) {
                    je.d();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.a) {
            case 0:
                Tm tm = (Tm) this.b;
                tm.b = false;
                tm.notifyDataSetInvalidated();
                break;
            default:
                ((Je) this.b).dismiss();
                break;
        }
    }
}
