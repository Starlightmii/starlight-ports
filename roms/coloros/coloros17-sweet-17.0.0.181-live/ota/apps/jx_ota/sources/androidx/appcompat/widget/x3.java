package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class x3 extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f897k;

    public x3(y3 y3Var, int i9) {
        this.f894h = 0;
        this.f897k = y3Var;
        this.f896j = i9;
        this.f895i = false;
    }

    @Override // androidx.core.view.a1
    public final void a() {
        switch (this.f894h) {
            case 0:
                if (!this.f895i) {
                    ((y3) this.f897k).f899a.setVisibility(this.f896j);
                }
                break;
            default:
                int i9 = this.f896j + 1;
                this.f896j = i9;
                g.j jVar = (g.j) this.f897k;
                if (i9 == jVar.f9012a.size()) {
                    a8.e eVar = jVar.d;
                    if (eVar != null) {
                        eVar.a();
                    }
                    this.f896j = 0;
                    this.f895i = false;
                    jVar.f9014e = false;
                }
                break;
        }
    }

    @Override // a8.e, androidx.core.view.a1
    public void b(View view) {
        switch (this.f894h) {
            case 0:
                this.f895i = true;
                break;
        }
    }

    @Override // a8.e, androidx.core.view.a1
    public final void c() {
        switch (this.f894h) {
            case 0:
                ((y3) this.f897k).f899a.setVisibility(0);
                break;
            default:
                if (!this.f895i) {
                    this.f895i = true;
                    a8.e eVar = ((g.j) this.f897k).d;
                    if (eVar != null) {
                        eVar.c();
                    }
                    break;
                }
                break;
        }
    }

    public x3(g.j jVar) {
        this.f894h = 1;
        this.f897k = jVar;
        this.f895i = false;
        this.f896j = 0;
    }
}
