package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class Kb implements P7 {
    public final String a;
    public final GradientType b;
    public final E0 c;
    public final E0 d;
    public final E0 e;
    public final E0 f;
    public final F0 g;
    public final ShapeStroke$LineCapType h;
    public final ShapeStroke$LineJoinType i;
    public final float j;
    public final ArrayList k;
    public final F0 l;
    public final boolean m;

    public Kb(String str, GradientType gradientType, E0 e0, E0 e1, E0 e2, E0 e3, F0 f0, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, ArrayList arrayList, F0 f1, boolean z) {
        this.a = str;
        this.b = gradientType;
        this.c = e0;
        this.d = e1;
        this.e = e2;
        this.f = e3;
        this.g = f0;
        this.h = shapeStroke$LineCapType;
        this.i = shapeStroke$LineJoinType;
        this.j = f;
        this.k = arrayList;
        this.l = f1;
        this.m = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new Lb(bVar, x2, this);
    }
}
