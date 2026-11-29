package com.oplus.anim.model.content;

import android.graphics.Paint;
import h8.o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeStroke$LineJoinType {
    public static final ShapeStroke$LineJoinType BEVEL;
    public static final ShapeStroke$LineJoinType MITER;
    public static final ShapeStroke$LineJoinType ROUND;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ShapeStroke$LineJoinType[] f7314a;

    static {
        ShapeStroke$LineJoinType shapeStroke$LineJoinType = new ShapeStroke$LineJoinType("MITER", 0);
        MITER = shapeStroke$LineJoinType;
        ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = new ShapeStroke$LineJoinType("ROUND", 1);
        ROUND = shapeStroke$LineJoinType2;
        ShapeStroke$LineJoinType shapeStroke$LineJoinType3 = new ShapeStroke$LineJoinType("BEVEL", 2);
        BEVEL = shapeStroke$LineJoinType3;
        f7314a = new ShapeStroke$LineJoinType[]{shapeStroke$LineJoinType, shapeStroke$LineJoinType2, shapeStroke$LineJoinType3};
    }

    public static ShapeStroke$LineJoinType valueOf(String str) {
        return (ShapeStroke$LineJoinType) Enum.valueOf(ShapeStroke$LineJoinType.class, str);
    }

    public static ShapeStroke$LineJoinType[] values() {
        return (ShapeStroke$LineJoinType[]) f7314a.clone();
    }

    public Paint.Join toPaintJoin() {
        int i9 = o.f9559b[ordinal()];
        if (i9 == 1) {
            return Paint.Join.BEVEL;
        }
        if (i9 == 2) {
            return Paint.Join.MITER;
        }
        if (i9 != 3) {
            return null;
        }
        return Paint.Join.ROUND;
    }
}
