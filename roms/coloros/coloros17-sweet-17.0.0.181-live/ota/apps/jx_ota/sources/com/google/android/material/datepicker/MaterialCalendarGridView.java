package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f5486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5487b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5486a = g0.f(null);
        if (u.f0(R.attr.windowFullscreen, getContext())) {
            setNextFocusLeftId(R$id.cancel_button);
            setNextFocusRightId(R$id.confirm_button);
        }
        this.f5487b = u.f0(R$attr.nestedScrollable, getContext());
        t0.j(this, new l(1));
    }

    public final x a() {
        return (x) super.getAdapter();
    }

    public final View b(int i9) {
        return getChildAt(i9 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (x) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((x) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iM;
        int width;
        int iM2;
        int width2;
        int i9;
        int width3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        x xVar = (x) super.getAdapter();
        DateSelector dateSelector = xVar.f5553b;
        androidx.constraintlayout.motion.widget.g gVar = xVar.d;
        Month month = xVar.f5552a;
        int iMax = Math.max(month.m(), getFirstVisiblePosition());
        int iMin = Math.min(xVar.b(), getLastVisiblePosition());
        Long item = xVar.getItem(iMax);
        Long item2 = xVar.getItem(iMin);
        Iterator it = dateSelector.d().iterator();
        while (it.hasNext()) {
            androidx.core.util.c cVar = (androidx.core.util.c) it.next();
            Object obj = cVar.f1374a;
            if (obj != null) {
                Object obj2 = cVar.f1375b;
                if (obj2 != null) {
                    Long l4 = (Long) obj;
                    long jLongValue = l4.longValue();
                    Long l10 = (Long) obj2;
                    long jLongValue2 = l10.longValue();
                    if (item == null || item2 == null || l4.longValue() > item2.longValue() || l10.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        it = it;
                        month = month;
                        xVar = xVar;
                    } else {
                        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
                        long jLongValue3 = item.longValue();
                        int i10 = month.d;
                        Iterator it2 = it;
                        Calendar calendar = materialCalendarGridView.f5486a;
                        if (jLongValue < jLongValue3) {
                            if (iMax % i10 == 0) {
                                right = 0;
                            } else {
                                right = !zIsLayoutRtl ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                            }
                            width = right;
                            iM = iMax;
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iM = month.m() + (calendar.get(5) - 1);
                            View viewB = materialCalendarGridView.b(iM);
                            width = (viewB.getWidth() / 2) + viewB.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            if ((iMin + 1) % i10 == 0) {
                                width2 = getWidth();
                            } else {
                                width2 = !zIsLayoutRtl ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                            }
                            iM2 = iMin;
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iM2 = month.m() + (calendar.get(5) - 1);
                            View viewB2 = materialCalendarGridView.b(iM2);
                            width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                        }
                        int itemId = (int) xVar.getItemId(iM);
                        int itemId2 = (int) xVar.getItemId(iM2);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            x xVar2 = xVar;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View viewB3 = materialCalendarGridView.b(numColumns);
                            int top = viewB3.getTop() + ((Rect) ((c) gVar.f1008a).c).top;
                            int i11 = width2;
                            int bottom = viewB3.getBottom() - ((Rect) ((c) gVar.f1008a).c).bottom;
                            if (zIsLayoutRtl) {
                                int i12 = iM2 > numColumns2 ? 0 : i11;
                                int width4 = numColumns > iM ? getWidth() : width;
                                i9 = i12;
                                width3 = width4;
                            } else {
                                i9 = numColumns > iM ? 0 : width;
                                width3 = iM2 > numColumns2 ? getWidth() : i11;
                            }
                            canvas.drawRect(i9, top, width3, bottom, (Paint) gVar.f1013h);
                            itemId++;
                            materialCalendarGridView = this;
                            month = month;
                            xVar = xVar2;
                            width2 = i11;
                        }
                        materialCalendarGridView = this;
                        it = it2;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        if (!z10) {
            super.onFocusChanged(false, i9, rect);
            return;
        }
        if (i9 == 33) {
            setSelection(((x) super.getAdapter()).b());
        } else if (i9 == 130) {
            setSelection(((x) super.getAdapter()).f5552a.m());
        } else {
            super.onFocusChanged(true, i9, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (!super.onKeyDown(i9, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((x) super.getAdapter()).f5552a.m()) {
            return true;
        }
        if (19 != i9) {
            return false;
        }
        setSelection(((x) super.getAdapter()).f5552a.m());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i9, int i10) {
        if (!this.f5487b) {
            super.onMeasure(i9, i10);
            return;
        }
        super.onMeasure(i9, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i9) {
        if (i9 < ((x) super.getAdapter()).f5552a.m()) {
            super.setSelection(((x) super.getAdapter()).f5552a.m());
        } else {
            super.setSelection(i9);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (x) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof x)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), x.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
