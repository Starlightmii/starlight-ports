package com.oplus.anim;

import android.content.Context;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class x implements d3.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5236b;

    public /* synthetic */ x(Context context, int i7) {
        this.f5235a = i7;
        this.f5236b = context;
    }

    @Override // d3.t
    public d3.s n(d3.y yVar) {
        switch (this.f5235a) {
            case 1:
                return new d3.o(this.f5236b, 0);
            case 2:
                return new d3.b(this.f5236b, yVar.a(Integer.class, InputStream.class));
            default:
                return new d3.o(this.f5236b, 2);
        }
    }
}
