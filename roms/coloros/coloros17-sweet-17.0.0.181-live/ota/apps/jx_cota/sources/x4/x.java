package x4;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class x extends l5.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final x f10682r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final x f10683s;

    public x(Context context, x xVar) {
        super(context, 1);
        this.f10682r = null;
        this.f10683s = null;
        if (xVar == null) {
            this.f10682r = new x(context, this);
        } else {
            this.f10683s = xVar;
        }
        this.f6959k = false;
        this.j = false;
    }

    @Override // l5.i, l5.f
    public final void e() {
        x xVar = this.f10682r;
        if (xVar != null) {
            super.e();
        }
        x xVar2 = this.f10683s;
        if (xVar2 != null) {
            super.e();
        }
        super.e();
    }

    @Override // l5.i, l5.f
    public final void f() {
        x xVar = this.f10682r;
        if (xVar != null) {
            super.f();
        }
        x xVar2 = this.f10683s;
        if (xVar2 != null) {
            super.f();
        }
        super.f();
    }
}
