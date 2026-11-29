package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0113d4 {
    public COUIRecyclerView a;
    public int b;
    public OrientationHelper c;
    public RecyclerView.LayoutManager d;
    public Context e;
    public C0085c4 f;

    public static boolean c(Context context) {
        return context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9 A[SYNTHETIC] */
    public final View a(RecyclerView.LayoutManager layoutManager) {
        int startAfterPadding;
        View childAt;
        int decoratedStart;
        int iAbs;
        View view = null;
        if (layoutManager.canScrollHorizontally()) {
            int i = this.b;
            int i2 = 0;
            int i3 = IntCompanionObject.MAX_VALUE;
            if (i == 2) {
                OrientationHelper orientationHelperB = b(layoutManager);
                int childCount = layoutManager.getChildCount();
                if (childCount != 0) {
                    int totalSpace = (orientationHelperB.getTotalSpace() / 2) + orientationHelperB.getStartAfterPadding();
                    while (i2 < childCount) {
                        View childAt2 = layoutManager.getChildAt(i2);
                        int iAbs2 = Math.abs(((layoutManager.getDecoratedMeasuredWidth(childAt2) / 2) + layoutManager.getDecoratedLeft(childAt2)) - totalSpace);
                        if (iAbs2 < i3) {
                            view = childAt2;
                            i3 = iAbs2;
                        }
                        i2++;
                    }
                    return view;
                }
            } else {
                if (i == 1) {
                    OrientationHelper orientationHelperB2 = b(layoutManager);
                    int childCount2 = layoutManager.getChildCount();
                    if (childCount2 != 0) {
                        if (layoutManager instanceof LinearLayoutManager) {
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            boolean z = linearLayoutManager.findFirstCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1;
                            boolean z2 = linearLayoutManager.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1;
                            if (!z && !z2) {
                                if (c(this.e)) {
                                    startAfterPadding = orientationHelperB2.getEndAfterPadding();
                                } else {
                                    startAfterPadding = orientationHelperB2.getStartAfterPadding();
                                }
                                while (i2 < childCount2) {
                                    childAt = layoutManager.getChildAt(i2);
                                    if (c(this.e)) {
                                        decoratedStart = orientationHelperB2.getDecoratedEnd(childAt);
                                    } else {
                                        decoratedStart = orientationHelperB2.getDecoratedStart(childAt);
                                    }
                                    iAbs = Math.abs(decoratedStart - startAfterPadding);
                                    if (iAbs < i3) {
                                        view = childAt;
                                        i3 = iAbs;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (c(this.e)) {
                                startAfterPadding = orientationHelperB2.getEndAfterPadding();
                            } else {
                                startAfterPadding = orientationHelperB2.getStartAfterPadding();
                            }
                            while (i2 < childCount2) {
                                childAt = layoutManager.getChildAt(i2);
                                if (c(this.e)) {
                                    decoratedStart = orientationHelperB2.getDecoratedEnd(childAt);
                                } else {
                                    decoratedStart = orientationHelperB2.getDecoratedStart(childAt);
                                }
                                iAbs = Math.abs(decoratedStart - startAfterPadding);
                                if (iAbs < i3) {
                                    view = childAt;
                                    i3 = iAbs;
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
        return view;
    }

    public final OrientationHelper b(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.c;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.c = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.c;
    }

    public final void d() {
        View viewA;
        int decoratedStart;
        int startAfterPadding;
        RecyclerView.LayoutManager layoutManager = this.d;
        if (layoutManager == null || layoutManager != this.a.getLayoutManager()) {
            this.d = this.a.getLayoutManager();
        }
        RecyclerView.LayoutManager layoutManager2 = this.d;
        if (layoutManager2 == null || (viewA = a(layoutManager2)) == null) {
            return;
        }
        int i = this.b;
        if (i == 2) {
            int totalSpace = (b(layoutManager2).getTotalSpace() / 2) + b(layoutManager2).getStartAfterPadding();
            int itemCount = layoutManager2.getItemCount() - 1;
            if (layoutManager2.getPosition(viewA) == 0) {
                totalSpace = c(this.e) ? b(layoutManager2).getEndAfterPadding() - (b(layoutManager2).getDecoratedMeasurement(viewA) / 2) : (b(layoutManager2).getDecoratedMeasurement(viewA) / 2) + b(layoutManager2).getStartAfterPadding();
            }
            if (layoutManager2.getPosition(viewA) == itemCount) {
                totalSpace = c(this.e) ? (b(layoutManager2).getDecoratedMeasurement(viewA) / 2) + b(layoutManager2).getStartAfterPadding() : b(layoutManager2).getEndAfterPadding() - (b(layoutManager2).getDecoratedMeasurement(viewA) / 2);
            }
            int decoratedMeasurement = ((b(layoutManager2).getDecoratedMeasurement(viewA) / 2) + b(layoutManager2).getDecoratedStart(viewA)) - totalSpace;
            if (Math.abs(decoratedMeasurement) > 1.0f) {
                this.a.smoothScrollBy(decoratedMeasurement, 0);
                return;
            }
            return;
        }
        if (i == 1) {
            if (c(this.e)) {
                decoratedStart = b(layoutManager2).getDecoratedEnd(viewA);
                startAfterPadding = b(layoutManager2).getEndAfterPadding();
            } else {
                decoratedStart = b(layoutManager2).getDecoratedStart(viewA);
                startAfterPadding = b(layoutManager2).getStartAfterPadding();
            }
            int i2 = decoratedStart - startAfterPadding;
            if (Math.abs(i2) > 1.0f) {
                this.a.smoothScrollBy(i2, 0);
            }
        }
    }
}
