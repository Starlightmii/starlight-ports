package b3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import d3.s;
import d3.t;
import d3.y;

/* JADX INFO: loaded from: classes.dex */
public final class d implements t, d3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2529a;

    public /* synthetic */ d(Context context) {
        this.f2529a = context;
    }

    @Override // d3.g
    public Class a() {
        return Drawable.class;
    }

    @Override // d3.g
    public Object d(Resources resources, int i7, Resources.Theme theme) {
        Context context = this.f2529a;
        return z7.d.h(context, context, i7, theme);
    }

    @Override // d3.g
    public /* bridge */ /* synthetic */ void i(Object obj) {
    }

    @Override // d3.t
    public s n(y yVar) {
        return new d3.b(this.f2529a, this);
    }
}
