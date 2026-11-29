package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import com.bumptech.glide.manager.o;
import java.util.List;
import z2.n;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f2903k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a3.g f2904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.a f2905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r2.b f2906c;
    public final r2.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l.b f2908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f2909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r7.b f2910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2911i;
    public o3.e j;

    static {
        a aVar = new a();
        aVar.f2893a = q3.b.f8414a;
        f2903k = aVar;
    }

    public e(Context context, a3.g gVar, o oVar, r2.b bVar, r2.b bVar2, l.b bVar3, List list, n nVar, r7.b bVar4) {
        super(context.getApplicationContext());
        this.f2904a = gVar;
        this.f2906c = bVar;
        this.d = bVar2;
        this.f2907e = list;
        this.f2908f = bVar3;
        this.f2909g = nVar;
        this.f2910h = bVar4;
        this.f2911i = 4;
        this.f2905b = new a.a(oVar);
    }

    public final h a() {
        return (h) this.f2905b.get();
    }
}
