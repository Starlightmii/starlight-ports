package h8;

import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.model.content.ShapeStroke$LineCapType;
import com.oplus.anim.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GradientType f9520b;
    public final g8.a c;
    public final g8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.a f9521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g8.a f9522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g8.b f9523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineCapType f9524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f9525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f9526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f9527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g8.b f9528l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f9529m;

    public e(String str, GradientType gradientType, g8.a aVar, g8.a aVar2, g8.a aVar3, g8.a aVar4, g8.b bVar, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f3, ArrayList arrayList, g8.b bVar2, boolean z10) {
        this.f9519a = str;
        this.f9520b = gradientType;
        this.c = aVar;
        this.d = aVar2;
        this.f9521e = aVar3;
        this.f9522f = aVar4;
        this.f9523g = bVar;
        this.f9524h = shapeStroke$LineCapType;
        this.f9525i = shapeStroke$LineJoinType;
        this.f9526j = f3;
        this.f9527k = arrayList;
        this.f9528l = bVar2;
        this.f9529m = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new c8.i(iVar, cVar, this);
    }
}
