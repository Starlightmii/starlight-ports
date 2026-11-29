package com.google.android.material.slider;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.coui.appcompat.progressbar.q;
import com.google.android.material.R$string;
import j0.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o0.b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4671n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f4672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f4673p;

    public b(COUILoadingView cOUILoadingView) {
        super(cOUILoadingView);
        this.f4672o = new Rect();
        this.f4673p = null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // o0.b
    public final int e(float f2, float f10) {
        int i7;
        switch (this.f4671n) {
            case 0:
                int i10 = 0;
                while (true) {
                    d dVar = (d) this.f4673p;
                    if (i10 >= dVar.getValues().size()) {
                        return -1;
                    }
                    Rect rect = this.f4672o;
                    dVar.u(i10, rect);
                    if (rect.contains((int) f2, (int) f10)) {
                        return i10;
                    }
                    i10++;
                }
                break;
            default:
                q qVar = (q) this.f4673p;
                if (f2 >= 0.0f) {
                    COUILoadingView cOUILoadingView = (COUILoadingView) qVar.f3684b;
                    if (f2 <= cOUILoadingView.f3622c && f10 >= 0.0f && f10 <= cOUILoadingView.d) {
                        i7 = 0;
                    }
                    if (i7 >= 0) {
                        return i7;
                    }
                    return Integer.MIN_VALUE;
                }
                qVar.getClass();
                i7 = -1;
                if (i7 >= 0) {
                    return i7;
                }
                return Integer.MIN_VALUE;
        }
    }

    @Override // o0.b
    public final void f(ArrayList arrayList) {
        switch (this.f4671n) {
            case 0:
                for (int i7 = 0; i7 < ((d) this.f4673p).getValues().size(); i7++) {
                    arrayList.add(Integer.valueOf(i7));
                }
                break;
            default:
                int i10 = 0;
                while (true) {
                    ((q) this.f4673p).getClass();
                    if (i10 < 1) {
                        arrayList.add(Integer.valueOf(i10));
                        i10++;
                    }
                    break;
                }
                break;
        }
    }

    @Override // o0.b
    public final boolean j(int i7, int i10, Bundle bundle) {
        switch (this.f4671n) {
            case 0:
                d dVar = (d) this.f4673p;
                if (!dVar.isEnabled()) {
                    return false;
                }
                if (i10 == 4096 || i10 == 8192) {
                    float fRound = dVar.J;
                    if (fRound == 0.0f) {
                        fRound = 1.0f;
                    }
                    float f2 = (dVar.F - dVar.E) / fRound;
                    float f10 = 20;
                    if (f2 > f10) {
                        fRound *= Math.round(f2 / f10);
                    }
                    if (i10 == 8192) {
                        fRound = -fRound;
                    }
                    if (dVar.j()) {
                        fRound = -fRound;
                    }
                    if (!dVar.s(t2.d.e(dVar.getValues().get(i7).floatValue() + fRound, dVar.getValueFrom(), dVar.getValueTo()), i7)) {
                        return false;
                    }
                    dVar.v();
                    dVar.postInvalidate();
                    g(i7, 0);
                } else {
                    if (i10 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !dVar.s(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"), i7)) {
                        return false;
                    }
                    dVar.v();
                    dVar.postInvalidate();
                    g(i7, 0);
                }
                return true;
            default:
                if (i10 != 16) {
                    return false;
                }
                ((q) this.f4673p).getClass();
                return true;
        }
    }

    @Override // o0.b
    public void k(int i7, AccessibilityEvent accessibilityEvent) {
        switch (this.f4671n) {
            case 1:
                String simpleName = ((COUILoadingView) ((q) this.f4673p).f3684b).f3627i;
                if (simpleName == null) {
                    simpleName = q.class.getSimpleName();
                }
                accessibilityEvent.setContentDescription(simpleName);
                break;
        }
    }

    @Override // o0.b
    public final void m(int i7, g gVar) {
        switch (this.f4671n) {
            case 0:
                gVar.b(j0.b.f6402o);
                d dVar = (d) this.f4673p;
                List<Float> values = dVar.getValues();
                Float f2 = values.get(i7);
                float fFloatValue = f2.floatValue();
                float valueFrom = dVar.getValueFrom();
                float valueTo = dVar.getValueTo();
                if (dVar.isEnabled()) {
                    if (fFloatValue > valueFrom) {
                        gVar.a(8192);
                    }
                    if (fFloatValue < valueTo) {
                        gVar.a(4096);
                    }
                }
                gVar.f6407a.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
                gVar.i(SeekBar.class.getName());
                StringBuilder sb = new StringBuilder();
                if (dVar.getContentDescription() != null) {
                    sb.append(dVar.getContentDescription());
                    sb.append(",");
                }
                if (values.size() > 1) {
                    sb.append(i7 == dVar.getValues().size() - 1 ? dVar.getContext().getString(R$string.material_slider_range_end) : i7 == 0 ? dVar.getContext().getString(R$string.material_slider_range_start) : "");
                    sb.append(String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : "%.2f", f2));
                }
                gVar.k(sb.toString());
                Rect rect = this.f4672o;
                dVar.u(i7, rect);
                gVar.h(rect);
                break;
            default:
                Rect rect2 = this.f4672o;
                if (i7 >= 0) {
                    ((q) this.f4673p).getClass();
                    if (i7 < 1) {
                        q qVar = (q) this.f4673p;
                        if (i7 == 0) {
                            COUILoadingView cOUILoadingView = (COUILoadingView) qVar.f3684b;
                            rect2.set(0, 0, cOUILoadingView.f3622c, cOUILoadingView.d);
                        } else {
                            qVar.getClass();
                        }
                    }
                }
                String simpleName = ((COUILoadingView) ((q) this.f4673p).f3684b).f3627i;
                if (simpleName == null) {
                    simpleName = q.class.getSimpleName();
                }
                gVar.k(simpleName);
                gVar.h(rect2);
                ((q) this.f4673p).getClass();
                gVar.a(16);
                ((q) this.f4673p).getClass();
                AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
                if (i7 == -1) {
                    accessibilityNodeInfo.setSelected(true);
                }
                ((q) this.f4673p).getClass();
                if (i7 == -1) {
                    accessibilityNodeInfo.setEnabled(false);
                }
                break;
        }
    }

    public b(d dVar) {
        super(dVar);
        this.f4672o = new Rect();
        this.f4673p = dVar;
    }
}
