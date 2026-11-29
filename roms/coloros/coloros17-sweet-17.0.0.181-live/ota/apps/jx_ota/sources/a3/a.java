package a3;

import a0.c;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.customview.widget.b;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.coui.appcompat.progressbar.o;
import com.google.android.material.R$string;
import java.util.ArrayList;
import java.util.List;
import o9.e;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f139a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f140b;
    public Object c;

    public a(COUILoadingView cOUILoadingView) {
        super(cOUILoadingView);
        this.f140b = new Rect();
        this.c = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // androidx.customview.widget.b
    public final int getVirtualViewAt(float f3, float f10) {
        int i9;
        switch (this.f139a) {
            case 0:
                o oVar = (o) this.c;
                if (f3 >= 0.0f) {
                    COUILoadingView cOUILoadingView = (COUILoadingView) oVar.f4501b;
                    if (f3 <= cOUILoadingView.c && f10 >= 0.0f && f10 <= cOUILoadingView.d) {
                        i9 = 0;
                    }
                    if (i9 >= 0) {
                        return i9;
                    }
                    return Integer.MIN_VALUE;
                }
                oVar.getClass();
                i9 = -1;
                if (i9 >= 0) {
                    return i9;
                }
                return Integer.MIN_VALUE;
            default:
                int i10 = 0;
                while (true) {
                    com.google.android.material.slider.b bVar = (com.google.android.material.slider.b) this.c;
                    if (i10 >= bVar.getValues().size()) {
                        return -1;
                    }
                    Rect rect = this.f140b;
                    bVar.u(i10, rect);
                    if (rect.contains((int) f3, (int) f10)) {
                        return i10;
                    }
                    i10++;
                }
                break;
        }
    }

    @Override // androidx.customview.widget.b
    public final void getVisibleVirtualViews(List list) {
        switch (this.f139a) {
            case 0:
                int i9 = 0;
                while (true) {
                    ((o) this.c).getClass();
                    if (i9 < 1) {
                        ((ArrayList) list).add(Integer.valueOf(i9));
                        i9++;
                    }
                    break;
                }
                break;
            default:
                for (int i10 = 0; i10 < ((com.google.android.material.slider.b) this.c).getValues().size(); i10++) {
                    ((ArrayList) list).add(Integer.valueOf(i10));
                }
                break;
        }
    }

    @Override // androidx.customview.widget.b
    public final boolean onPerformActionForVirtualView(int i9, int i10, Bundle bundle) {
        switch (this.f139a) {
            case 0:
                if (i10 != 16) {
                    return false;
                }
                ((o) this.c).getClass();
                return true;
            default:
                com.google.android.material.slider.b bVar = (com.google.android.material.slider.b) this.c;
                if (!bVar.isEnabled()) {
                    return false;
                }
                if (i10 == 4096 || i10 == 8192) {
                    float fRound = bVar.P;
                    if (fRound == 0.0f) {
                        fRound = 1.0f;
                    }
                    float f3 = (bVar.L - bVar.K) / fRound;
                    float f10 = 20;
                    if (f3 > f10) {
                        fRound *= Math.round(f3 / f10);
                    }
                    if (i10 == 8192) {
                        fRound = -fRound;
                    }
                    if (bVar.j()) {
                        fRound = -fRound;
                    }
                    if (!bVar.s(e.h(bVar.getValues().get(i9).floatValue() + fRound, bVar.getValueFrom(), bVar.getValueTo()), i9)) {
                        return false;
                    }
                    bVar.v();
                    bVar.postInvalidate();
                    invalidateVirtualView(i9);
                } else {
                    if (i10 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !bVar.s(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"), i9)) {
                        return false;
                    }
                    bVar.v();
                    bVar.postInvalidate();
                    invalidateVirtualView(i9);
                }
                return true;
        }
    }

    @Override // androidx.customview.widget.b
    public void onPopulateEventForVirtualView(int i9, AccessibilityEvent accessibilityEvent) {
        switch (this.f139a) {
            case 0:
                String simpleName = ((COUILoadingView) ((o) this.c).f4501b).f4448i;
                if (simpleName == null) {
                    simpleName = o.class.getSimpleName();
                }
                accessibilityEvent.setContentDescription(simpleName);
                break;
        }
    }

    @Override // androidx.customview.widget.b
    public final void onPopulateNodeForVirtualView(int i9, a0.e eVar) {
        switch (this.f139a) {
            case 0:
                Rect rect = this.f140b;
                if (i9 >= 0) {
                    ((o) this.c).getClass();
                    if (i9 < 1) {
                        o oVar = (o) this.c;
                        if (i9 == 0) {
                            COUILoadingView cOUILoadingView = (COUILoadingView) oVar.f4501b;
                            rect.set(0, 0, cOUILoadingView.c, cOUILoadingView.d);
                        } else {
                            oVar.getClass();
                        }
                    }
                }
                String simpleName = ((COUILoadingView) ((o) this.c).f4501b).f4448i;
                if (simpleName == null) {
                    simpleName = o.class.getSimpleName();
                }
                eVar.j(simpleName);
                eVar.g(rect);
                ((o) this.c).getClass();
                eVar.a(16);
                ((o) this.c).getClass();
                AccessibilityNodeInfo accessibilityNodeInfo = eVar.f32a;
                if (i9 == -1) {
                    accessibilityNodeInfo.setSelected(true);
                }
                ((o) this.c).getClass();
                if (i9 == -1) {
                    accessibilityNodeInfo.setEnabled(false);
                }
                break;
            default:
                eVar.b(c.f28o);
                com.google.android.material.slider.b bVar = (com.google.android.material.slider.b) this.c;
                List<Float> values = bVar.getValues();
                Float f3 = values.get(i9);
                float fFloatValue = f3.floatValue();
                float valueFrom = bVar.getValueFrom();
                float valueTo = bVar.getValueTo();
                if (bVar.isEnabled()) {
                    if (fFloatValue > valueFrom) {
                        eVar.a(Segment.SIZE);
                    }
                    if (fFloatValue < valueTo) {
                        eVar.a(4096);
                    }
                }
                eVar.f32a.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
                eVar.h(SeekBar.class.getName());
                StringBuilder sb2 = new StringBuilder();
                if (bVar.getContentDescription() != null) {
                    sb2.append(bVar.getContentDescription());
                    sb2.append(",");
                }
                if (values.size() > 1) {
                    sb2.append(i9 == bVar.getValues().size() - 1 ? bVar.getContext().getString(R$string.material_slider_range_end) : i9 == 0 ? bVar.getContext().getString(R$string.material_slider_range_start) : "");
                    sb2.append(String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : "%.2f", f3));
                }
                eVar.j(sb2.toString());
                Rect rect2 = this.f140b;
                bVar.u(i9, rect2);
                eVar.g(rect2);
                break;
        }
    }

    public a(com.google.android.material.slider.b bVar) {
        super(bVar);
        this.f140b = new Rect();
        this.c = bVar;
    }
}
