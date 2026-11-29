package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class f implements vg {
    public boolean a;
    public int b;
    public /* synthetic */ ActionBarContextView c;

    @Override // defpackage.vg
    public final void a() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.c;
        actionBarContextView.f = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    @Override // defpackage.vg
    public final void b() {
        this.a = true;
    }

    @Override // defpackage.vg
    public final void c() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }
}
