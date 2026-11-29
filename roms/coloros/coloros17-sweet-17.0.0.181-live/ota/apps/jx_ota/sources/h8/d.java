package h8;

import android.graphics.Path;
import com.oplus.anim.model.content.GradientType;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GradientType f9513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f9514b;
    public final g8.a c;
    public final g8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.a f9515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g8.a f9516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9518h;

    public d(String str, GradientType gradientType, Path.FillType fillType, g8.a aVar, g8.a aVar2, g8.a aVar3, g8.a aVar4, boolean z10) {
        this.f9513a = gradientType;
        this.f9514b = fillType;
        this.c = aVar;
        this.d = aVar2;
        this.f9515e = aVar3;
        this.f9516f = aVar4;
        this.f9517g = str;
        this.f9518h = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new c8.h(iVar, aVar, cVar, this);
    }
}
