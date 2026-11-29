package h8;

import com.oplus.anim.model.content.ShapeStroke$LineCapType;
import com.oplus.anim.model.content.ShapeStroke$LineJoinType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f9559b;

    static {
        int[] iArr = new int[ShapeStroke$LineJoinType.values().length];
        f9559b = iArr;
        try {
            iArr[ShapeStroke$LineJoinType.BEVEL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9559b[ShapeStroke$LineJoinType.MITER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f9559b[ShapeStroke$LineJoinType.ROUND.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[ShapeStroke$LineCapType.values().length];
        f9558a = iArr2;
        try {
            iArr2[ShapeStroke$LineCapType.BUTT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f9558a[ShapeStroke$LineCapType.ROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f9558a[ShapeStroke$LineCapType.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
