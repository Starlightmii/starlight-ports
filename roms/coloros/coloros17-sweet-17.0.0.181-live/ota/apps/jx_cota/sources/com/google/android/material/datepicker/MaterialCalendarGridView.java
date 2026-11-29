package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.internal.ViewUtils;
import i0.o0;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4406b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4405a = i0.f(null);
        if (w.m(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(R$id.cancel_button);
            setNextFocusRightId(R$id.confirm_button);
        }
        this.f4406b = w.m(getContext(), R$attr.nestedScrollable);
        o0.j(this, new m(1));
    }

    public final z a() {
        return (z) super.getAdapter();
    }

    public final View b(int i7) {
        return getChildAt(i7 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (z) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((z) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iM;
        int width;
        int iM2;
        int width2;
        int width3;
        int i7;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        z zVar = (z) super.getAdapter();
        DateSelector dateSelector = zVar.f4512b;
        c cVar = zVar.d;
        Month month = zVar.f4511a;
        int iMax = Math.max(month.m(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(zVar.b(), materialCalendarGridView.getLastVisiblePosition());
        Long item = zVar.getItem(iMax);
        Long item2 = zVar.getItem(iMin);
        ArrayList arrayListD = dateSelector.d();
        int size = arrayListD.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListD.get(i10);
            i10++;
            h0.b bVar = (h0.b) obj;
            Object obj2 = bVar.f6115a;
            if (obj2 != null) {
                Object obj3 = bVar.f6116b;
                if (obj3 != null) {
                    Long l2 = (Long) obj2;
                    long jLongValue = l2.longValue();
                    Long l4 = (Long) obj3;
                    long jLongValue2 = l4.longValue();
                    if (item == null || item2 == null || l2.longValue() > item2.longValue() || l4.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        month = month;
                        iMax = iMax;
                        i10 = i10;
                        arrayListD = arrayListD;
                        zVar = zVar;
                    } else {
                        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(materialCalendarGridView);
                        long jLongValue3 = item.longValue();
                        ArrayList arrayList = arrayListD;
                        int i11 = month.d;
                        Calendar calendar = materialCalendarGridView.f4405a;
                        if (jLongValue < jLongValue3) {
                            if (iMax % i11 == 0) {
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
                            if ((iMin + 1) % i11 == 0) {
                                width2 = materialCalendarGridView.getWidth();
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
                        Month month2 = month;
                        int i12 = iMax;
                        int itemId = (int) zVar.getItemId(iM);
                        int itemId2 = (int) zVar.getItemId(iM2);
                        int i13 = itemId;
                        while (i13 <= itemId2) {
                            z zVar2 = zVar;
                            int numColumns = materialCalendarGridView.getNumColumns() * i13;
                            int i14 = width2;
                            int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                            View viewB3 = materialCalendarGridView.b(numColumns);
                            int top = viewB3.getTop() + ((Rect) cVar.f4425a.f10282b).top;
                            int i15 = itemId2;
                            int bottom = viewB3.getBottom() - ((Rect) cVar.f4425a.f10282b).bottom;
                            if (zIsLayoutRtl) {
                                int i16 = iM2 > numColumns2 ? 0 : i14;
                                width3 = numColumns > iM ? getWidth() : width;
                                i7 = i16;
                            } else {
                                i7 = numColumns > iM ? 0 : width;
                                width3 = iM2 > numColumns2 ? getWidth() : i14;
                            }
                            canvas.drawRect(i7, top, width3, bottom, cVar.f4431h);
                            i13++;
                            materialCalendarGridView = this;
                            zVar = zVar2;
                            width2 = i14;
                            itemId2 = i15;
                        }
                        materialCalendarGridView = this;
                        month = month2;
                        iMax = i12;
                        i10 = i10;
                        arrayListD = arrayList;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z10, int i7, Rect rect) {
        if (!z10) {
            super.onFocusChanged(false, i7, rect);
            return;
        }
        if (i7 == 33) {
            setSelection(((z) super.getAdapter()).b());
        } else if (i7 == 130) {
            setSelection(((z) super.getAdapter()).f4511a.m());
        } else {
            super.onFocusChanged(true, i7, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (!super.onKeyDown(i7, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((z) super.getAdapter()).f4511a.m()) {
            return true;
        }
        if (19 != i7) {
            return false;
        }
        setSelection(((z) super.getAdapter()).f4511a.m());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i7, int i10) {
        if (!this.f4406b) {
            super.onMeasure(i7, i10);
            return;
        }
        super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i7) {
        if (i7 < ((z) super.getAdapter()).f4511a.m()) {
            super.setSelection(((z) super.getAdapter()).f4511a.m());
        } else {
            super.setSelection(i7);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (z) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof z)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), z.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
