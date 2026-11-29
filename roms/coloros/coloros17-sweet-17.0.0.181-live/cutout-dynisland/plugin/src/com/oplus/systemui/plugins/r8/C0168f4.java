package com.oplus.systemui.plugins.r8;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0168f4 extends C0604um {
    public final double O = 5.0d;
    public final double P = 0.05d;
    public final C0140e4 Q;

    public C0168f4(C0140e4 c0140e4) {
        this.Q = c0140e4;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    @Override // com.oplus.systemui.plugins.r8.C0604um
    public final void g(int i, int i2) {
        int childCount;
        float f;
        float f2;
        View childAt;
        float fAbs;
        int position;
        float fD;
        float f3;
        int i3;
        float f4;
        RecyclerView.LayoutManager layoutManager;
        float f5;
        super.g(i, i2);
        int i4 = this.G;
        if (i4 == 0) {
            return;
        }
        C0140e4 c0140e4 = this.Q;
        RecyclerView.LayoutManager layoutManagerE = c0140e4.e();
        if (layoutManagerE != null && (childCount = layoutManagerE.getChildCount()) != 0) {
            OrientationHelper orientationHelperF = c0140e4.f(layoutManagerE);
            float totalSpace = (orientationHelperF.getTotalSpace() / 2.0f) + orientationHelperF.getStartAfterPadding();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    if (C0140e4.f) {
                        Log.d("COUIGradualStopHelper", "getCenterToEdgeOffsetInVelocityDirection has no center item");
                    }
                    f = 0.0f;
                    break;
                }
                View childAt2 = layoutManagerE.getChildAt(i5);
                if (childAt2 != null) {
                    int decoratedStart = orientationHelperF.getDecoratedStart(childAt2);
                    int decoratedEnd = orientationHelperF.getDecoratedEnd(childAt2);
                    float f6 = decoratedStart;
                    if (totalSpace >= f6) {
                        float f7 = decoratedEnd;
                        if (totalSpace <= f7) {
                            if (i2 <= 0) {
                                if (i2 >= 0) {
                                    float f8 = f6 - totalSpace;
                                    f = f7 - totalSpace;
                                    if (Math.abs(f8) > Math.abs(f)) {
                                        break;
                                    }
                                    f = f8;
                                    break;
                                }
                                f = f6 - totalSpace;
                                break;
                            }
                            f = f7 - totalSpace;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i5++;
            }
        } else {
            f = 0.0f;
            break;
        }
        boolean z = C0196g4.p;
        if (z) {
            Log.d("GradualStopOverScroller", this + "[ simulateSplineDistance = " + i4 + " edgeDistance = " + f + " ]");
        }
        if (f != 0.0f && Math.abs(i4) <= Math.abs(f)) {
            a(0.0f);
            int iA = (int) c0140e4.a();
            if (z) {
                Log.d("GradualStopOverScroller", this + " childCenterDiff " + iA + " ]");
            }
            q(0, iA, iA, true);
            return;
        }
        RecyclerView.LayoutManager layoutManagerE2 = c0140e4.e();
        if (layoutManagerE2 == null) {
            f2 = 0.0f;
            fD = 0.0f;
        } else {
            int childCount2 = layoutManagerE2.getChildCount();
            int itemCount = layoutManagerE2.getItemCount();
            if (childCount2 == 0 || itemCount == 0) {
                f2 = 0.0f;
                fD = 0.0f;
            } else {
                RecyclerView.LayoutManager layoutManagerE3 = c0140e4.e();
                OrientationHelper orientationHelperF2 = c0140e4.f(layoutManagerE3);
                float totalSpace2 = (orientationHelperF2.getTotalSpace() / 2.0f) + orientationHelperF2.getStartAfterPadding();
                boolean z2 = !c0140e4.g(c0140e4.b) ? i2 <= 0 : i2 >= 0;
                int childCount3 = layoutManagerE3.getChildCount();
                int itemCount2 = layoutManagerE3.getItemCount();
                RecyclerView.LayoutManager layoutManagerE4 = c0140e4.e();
                int childCount4 = layoutManagerE4.getChildCount();
                f2 = 0.0f;
                OrientationHelper orientationHelperF3 = c0140e4.f(layoutManagerE4);
                float totalSpace3 = (orientationHelperF3.getTotalSpace() / 2.0f) + orientationHelperF3.getStartAfterPadding();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount4) {
                        childAt = null;
                        break;
                    }
                    int i7 = childCount4;
                    childAt = layoutManagerE4.getChildAt(i6);
                    if (childAt != null) {
                        layoutManager = layoutManagerE4;
                        int decoratedStart2 = orientationHelperF3.getDecoratedStart(childAt);
                        f5 = totalSpace3;
                        int decoratedEnd2 = orientationHelperF3.getDecoratedEnd(childAt);
                        if (f5 >= decoratedStart2 && f5 <= decoratedEnd2) {
                            break;
                        }
                    } else {
                        layoutManager = layoutManagerE4;
                        f5 = totalSpace3;
                    }
                    i6++;
                    childCount4 = i7;
                    layoutManagerE4 = layoutManager;
                    totalSpace3 = f5;
                }
                int position2 = childAt != null ? layoutManagerE3.getPosition(childAt) : -1;
                if (childAt == null || position2 == -1) {
                    fAbs = 0.0f;
                    position = 0;
                } else {
                    position = z2 ? position2 + 1 : position2 - 1;
                    if (position < 0 || position >= itemCount2) {
                        fD = c0140e4.d(childAt) - totalSpace2;
                        if (i2 * fD <= 0.0f || Math.abs(fD) <= Math.abs(i4)) {
                            fD = i4;
                        }
                    } else {
                        RecyclerView.LayoutManager layoutManagerE5 = c0140e4.e();
                        if (layoutManagerE5 == null) {
                            f4 = 0.0f;
                        } else {
                            OrientationHelper orientationHelperF4 = c0140e4.f(layoutManagerE5);
                            int decoratedEnd3 = orientationHelperF4.getDecoratedEnd(childAt);
                            int decoratedStart3 = orientationHelperF4.getDecoratedStart(childAt);
                            int iC = c0140e4.c(position);
                            int iB = c0140e4.b(position);
                            int i8 = z2 ? 1 : -1;
                            if (c0140e4.g(c0140e4.b)) {
                                i3 = z2 ? -1 : 1;
                            } else {
                                i3 = i8;
                            }
                            f4 = ((((iC * i3) + iB) * i3) / 2.0f) + (i3 == 1 ? decoratedEnd3 : decoratedStart3);
                        }
                        fAbs = Math.abs(f4 - totalSpace2);
                    }
                }
                if (fAbs == 0.0f) {
                    float f9 = Float.MAX_VALUE;
                    int i9 = 0;
                    while (true) {
                        float f10 = fAbs;
                        if (i9 >= childCount3) {
                            break;
                        }
                        View childAt3 = layoutManagerE3.getChildAt(i9);
                        if (childAt3 == null) {
                            f3 = f9;
                        } else {
                            float fD2 = c0140e4.d(childAt3) - totalSpace2;
                            f3 = f9;
                            if (i2 * fD2 > 0.0f && Math.abs(fD2) < Math.abs(f3)) {
                                float fAbs2 = Math.abs(fD2);
                                position = layoutManagerE3.getPosition(childAt3);
                                fAbs = fAbs2;
                                f9 = fD2;
                            }
                            i9++;
                        }
                        fAbs = f10;
                        f9 = f3;
                        i9++;
                    }
                }
                boolean z3 = C0140e4.f;
                if (z3) {
                    StringBuilder sbN = com.heytap.log.a.n("initialVelocity:", i2, i4, " distance:", " centerAdapterPosition:");
                    com.heytap.log.a.x(sbN, position2, " startPos:", position, " displacement:");
                    sbN.append(fAbs);
                    sbN.append(" itemCount:");
                    sbN.append(itemCount2);
                    Log.d("COUIGradualStopHelper", sbN.toString());
                }
                int iAbs = Math.abs(i4);
                int i10 = z2 ? 1 : -1;
                if (c0140e4.g(c0140e4.b)) {
                    i10 = z2 ? -1 : 1;
                }
                int i11 = 0;
                while (true) {
                    if (fAbs >= iAbs || position < 0 || position >= itemCount2) {
                        fD = i10 * fAbs;
                    } else {
                        int iC2 = c0140e4.c(position);
                        float fB = ((c0140e4.b(position) - (i10 * iC2)) / 2.0f) + fAbs;
                        int i12 = iAbs;
                        boolean z4 = z3;
                        if (z3) {
                            Log.d("COUIGradualStopHelper", "displacement:" + fB + " nextPos:" + position + " offset:" + iC2);
                        }
                        position = z2 ? position + 1 : position - 1;
                        int i13 = i11 + 1;
                        if (position >= 0 && position < itemCount2 && i13 <= 1000) {
                            int iB2 = c0140e4.b(position);
                            i11 = i13;
                            if (iB2 != -1 && iB2 >= 0) {
                                int iC3 = c0140e4.c(position);
                                C0140e4 c0140e5 = c0140e4;
                                float fB2 = (((i10 * iC3) + c0140e4.b(position)) / 2.0f) + fB;
                                if (z4) {
                                    Log.d("COUIGradualStopHelper", "displacement:" + fB2 + " nextPos:" + position + " offset:" + iC3 + " nextItemWidth:" + iB2);
                                }
                                iAbs = i12;
                                fAbs = fB2;
                                z3 = z4;
                                c0140e4 = c0140e5;
                            }
                        }
                        fD = i4;
                    }
                }
            }
        }
        if (C0196g4.p) {
            Log.d("GradualStopOverScroller", this + "[ adaptDistance = " + fD + " ]");
        }
        if (fD != f2) {
            a(fD);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0604um
    public final double h() {
        return this.P;
    }

    @Override // com.oplus.systemui.plugins.r8.C0604um
    public final double j() {
        return this.O;
    }

    @Override // com.oplus.systemui.plugins.r8.C0604um
    public final double k(float f) {
        return 1.0d;
    }
}
