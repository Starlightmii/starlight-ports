package com.coui.appcompat.preference;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.t0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class t extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4331b;
    public final int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f4335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PreferenceScreen f4337j;

    public t(Context context, PreferenceScreen preferenceScreen) {
        this.f4331b = a8.e.v(R$attr.couiColorDivider, context);
        this.c = Math.round(context.getResources().getDimension(R$dimen.coui_list_divider_height));
        Paint paint = new Paint(1);
        this.f4330a = paint;
        paint.setColor(this.f4331b);
        int alpha = this.f4330a.getAlpha();
        this.f4333f = alpha;
        this.f4332e = alpha;
        this.f4335h = new int[2];
        this.f4336i = new int[2];
        this.f4337j = preferenceScreen;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:6:0x0017  */
    @Override // androidx.recyclerview.widget.b1
    public final void c(Canvas canvas, RecyclerView recyclerView) {
        t0 adapter;
        View childAt;
        Object objC;
        int childAdapterPosition;
        boolean zD;
        int childCount = recyclerView.getChildCount();
        this.f4334g = -1;
        int i9 = 0;
        while (i9 < childCount) {
            View childAt2 = recyclerView.getChildAt(i9);
            if (this.f4337j != null) {
                View childAt3 = recyclerView.getChildAt(i9);
                if (childAt3 == null) {
                    adapter = recyclerView.getAdapter();
                    if (adapter instanceof androidx.preference.u) {
                        childAt = recyclerView.getChildAt(i9);
                        View childAt4 = recyclerView.getChildAt(i9 + 1);
                        if ((childAt == null && childAt.getAlpha() < 1.0f) || ((childAt4 != null && childAt4.getAlpha() < 1.0f) || (objC = ((androidx.preference.u) adapter).c(recyclerView.getChildAdapterPosition(childAt))) == null || !(objC instanceof androidx.recyclerview.widget.j))) {
                            zD = false;
                        }
                    } else {
                        zD = false;
                    }
                } else {
                    t0 adapter2 = recyclerView.getAdapter();
                    if ((adapter2 instanceof androidx.preference.u) && (childAdapterPosition = recyclerView.getChildAdapterPosition(childAt3)) != -1) {
                        androidx.preference.u uVar = (androidx.preference.u) adapter2;
                        Preference preferenceC = uVar.c(childAdapterPosition);
                        if (!(childAt3 instanceof COUICardListSelectedItemLayout) || !((COUICardListSelectedItemLayout) childAt3).getIsSelected()) {
                            if (preferenceC instanceof COUIPreference) {
                                boolean z10 = preferenceC.C;
                            }
                            int i10 = childAdapterPosition + 1;
                            if (i10 < ((androidx.preference.u) adapter2).c.size()) {
                                Preference preferenceC2 = uVar.c(i10);
                                if (preferenceC2 instanceof COUIPreference) {
                                    boolean z11 = preferenceC2.C;
                                }
                                View childAt5 = recyclerView.getChildAt(i9 + 1);
                                if (childAt5 == null || recyclerView.getChildAdapterPosition(childAt5) != i10 || !(childAt5 instanceof COUICardListSelectedItemLayout) || childAt5.getVisibility() != 0 || childAt5.getHeight() <= 0 || !((COUICardListSelectedItemLayout) childAt5).getIsSelected()) {
                                    adapter = recyclerView.getAdapter();
                                    if (adapter instanceof androidx.preference.u) {
                                        childAt = recyclerView.getChildAt(i9);
                                        View childAt6 = recyclerView.getChildAt(i9 + 1);
                                        zD = childAt == null ? ((androidx.recyclerview.widget.j) objC).d() : ((androidx.recyclerview.widget.j) objC).d();
                                    }
                                }
                            } else {
                                adapter = recyclerView.getAdapter();
                                if (adapter instanceof androidx.preference.u) {
                                    childAt = recyclerView.getChildAt(i9);
                                    View childAt7 = recyclerView.getChildAt(i9 + 1);
                                    if (childAt == null) {
                                    }
                                }
                            }
                        }
                        zD = false;
                    } else {
                        adapter = recyclerView.getAdapter();
                        if (adapter instanceof androidx.preference.u) {
                            childAt = recyclerView.getChildAt(i9);
                            View childAt8 = recyclerView.getChildAt(i9 + 1);
                            if (childAt == null) {
                            }
                        } else {
                            zD = false;
                        }
                    }
                }
            } else {
                zD = false;
            }
            if (zD) {
                boolean z12 = childAt2.getLayoutDirection() == 1;
                int y6 = (int) (childAt2.getY() + childAt2.getHeight());
                if (this.f4334g != y6) {
                    this.f4334g = y6;
                    int iMax = Math.max(1, this.c) + y6;
                    int x = (int) (childAt2.getX() + (z12 ? d(i9, recyclerView) : e(i9, recyclerView)));
                    int x2 = (int) ((childAt2.getX() + childAt2.getWidth()) - (z12 ? e(i9, recyclerView) : d(i9, recyclerView)));
                    int i11 = this.d;
                    this.f4330a.setAlpha((i11 == i9 || i11 + (-1) == i9) ? this.f4332e : this.f4333f);
                    canvas.drawRect(x, y6, x2, iMax, this.f4330a);
                }
            }
            i9++;
        }
    }

    public final int d(int i9, RecyclerView recyclerView) {
        if (this.f4337j == null) {
            return 0;
        }
        t0 adapter = recyclerView.getAdapter();
        if (adapter instanceof androidx.preference.u) {
            View childAt = recyclerView.getChildAt(i9);
            Object objC = ((androidx.preference.u) adapter).c(recyclerView.getChildAdapterPosition(childAt));
            if (objC != null && (objC instanceof androidx.recyclerview.widget.j)) {
                childAt.getLayoutDirection();
                return ((androidx.recyclerview.widget.j) objC).c();
            }
        }
        return 0;
    }

    public final int e(int i9, RecyclerView recyclerView) {
        if (this.f4337j == null) {
            return 0;
        }
        t0 adapter = recyclerView.getAdapter();
        if (adapter instanceof androidx.preference.u) {
            View childAt = recyclerView.getChildAt(i9);
            Object objC = ((androidx.preference.u) adapter).c(recyclerView.getChildAdapterPosition(childAt));
            if (objC != null && (objC instanceof androidx.recyclerview.widget.j)) {
                boolean z10 = childAt.getLayoutDirection() == 1;
                androidx.recyclerview.widget.j jVar = (androidx.recyclerview.widget.j) objC;
                View viewE = jVar.e();
                if (viewE == null) {
                    return jVar.b();
                }
                int[] iArr = this.f4335h;
                childAt.getLocationInWindow(iArr);
                int[] iArr2 = this.f4336i;
                viewE.getLocationInWindow(iArr2);
                if (z10) {
                    return (childAt.getWidth() + iArr[0]) - ((viewE.getWidth() + iArr2[0]) - viewE.getPaddingStart());
                }
                return (viewE.getPaddingStart() + iArr2[0]) - iArr[0];
            }
        }
        return 0;
    }
}
