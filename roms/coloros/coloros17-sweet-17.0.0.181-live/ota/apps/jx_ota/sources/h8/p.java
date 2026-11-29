package h8;

import c8.u;
import com.oplus.anim.model.content.ShapeStroke$LineCapType;
import com.oplus.anim.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g8.b f9561b;
    public final ArrayList c;
    public final g8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.a f9562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g8.b f9563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ShapeStroke$LineCapType f9564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f9565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9567j;

    public p(String str, g8.b bVar, ArrayList arrayList, g8.a aVar, g8.a aVar2, g8.b bVar2, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f3, boolean z10) {
        this.f9560a = str;
        this.f9561b = bVar;
        this.c = arrayList;
        this.d = aVar;
        this.f9562e = aVar2;
        this.f9563f = bVar2;
        this.f9564g = shapeStroke$LineCapType;
        this.f9565h = shapeStroke$LineJoinType;
        this.f9566i = f3;
        this.f9567j = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new u(iVar, cVar, this);
    }
}
