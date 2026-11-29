package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Nl implements P7 {
    public final String a;
    public final F0 b;
    public final ArrayList c;
    public final E0 d;
    public final E0 e;
    public final F0 f;
    public final ShapeStroke$LineCapType g;
    public final ShapeStroke$LineJoinType h;
    public final float i;
    public final boolean j;

    public Nl(String str, F0 f0, ArrayList arrayList, E0 e0, E0 e1, F0 f1, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, boolean z) {
        this.a = str;
        this.b = f0;
        this.c = arrayList;
        this.d = e0;
        this.e = e1;
        this.f = f1;
        this.g = shapeStroke$LineCapType;
        this.h = shapeStroke$LineJoinType;
        this.i = f;
        this.j = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new Pm(bVar, x2, this);
    }
}
