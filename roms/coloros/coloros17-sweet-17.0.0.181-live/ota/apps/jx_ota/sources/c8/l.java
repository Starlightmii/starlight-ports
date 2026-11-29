package c8;

import com.oplus.anim.model.content.MergePaths$MergePathsMode;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2831a;

    static {
        int[] iArr = new int[MergePaths$MergePathsMode.values().length];
        f2831a = iArr;
        try {
            iArr[MergePaths$MergePathsMode.MERGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2831a[MergePaths$MergePathsMode.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2831a[MergePaths$MergePathsMode.SUBTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f2831a[MergePaths$MergePathsMode.INTERSECT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f2831a[MergePaths$MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
