package com.oplus.vfxsdk.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UniformType {
    public static final UniformType b;
    public static final UniformType c;
    public static final UniformType d;
    public static final UniformType e;
    public static final UniformType f;
    public static final UniformType g;
    public static final UniformType h;
    public static final UniformType i;
    public static final UniformType j;
    public static final UniformType k;
    public static final UniformType l;
    public static final UniformType m;
    public static final /* synthetic */ UniformType[] n;

    static {
        UniformType uniformType = new UniformType("Vec2", 0);
        b = uniformType;
        UniformType uniformType2 = new UniformType("Vec3", 1);
        c = uniformType2;
        UniformType uniformType3 = new UniformType("Vec4", 2);
        d = uniformType3;
        UniformType uniformType4 = new UniformType("Color", 3);
        e = uniformType4;
        UniformType uniformType5 = new UniformType("Int", 4);
        f = uniformType5;
        UniformType uniformType6 = new UniformType("Range", 5);
        g = uniformType6;
        UniformType uniformType7 = new UniformType("Float", 6);
        h = uniformType7;
        UniformType uniformType8 = new UniformType("UseFBO", 7);
        i = uniformType8;
        UniformType uniformType9 = new UniformType("FBO", 8);
        j = uniformType9;
        UniformType uniformType10 = new UniformType("Texture", 9);
        k = uniformType10;
        UniformType uniformType11 = new UniformType("fv", 10);
        l = uniformType11;
        UniformType uniformType12 = new UniformType("Event", 11);
        m = uniformType12;
        UniformType[] uniformTypeArr = {uniformType, uniformType2, uniformType3, uniformType4, uniformType5, uniformType6, uniformType7, uniformType8, uniformType9, uniformType10, uniformType11, uniformType12};
        n = uniformTypeArr;
        kotlin.enums.a.a(uniformTypeArr);
    }

    public static UniformType valueOf(String str) {
        return (UniformType) Enum.valueOf(UniformType.class, str);
    }

    public static UniformType[] values() {
        return (UniformType[]) n.clone();
    }
}
