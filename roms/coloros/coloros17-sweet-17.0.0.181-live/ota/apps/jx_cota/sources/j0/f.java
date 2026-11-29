package j0;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo.CollectionItemInfo f6406a;

    public f(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f6406a = collectionItemInfo;
    }

    public static f a(int i7, int i10, int i11, int i12, boolean z10) {
        return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i7, i10, i11, i12, false, z10));
    }
}
