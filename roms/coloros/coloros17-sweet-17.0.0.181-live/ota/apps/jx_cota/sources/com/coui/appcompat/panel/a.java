package com.coui.appcompat.panel;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import w3.e;
import y3.f;
import y3.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3388b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f3387a = i7;
        this.f3388b = obj;
    }

    @Override // y3.f
    public final void onAnimationUpdate(g gVar, float f2, float f10) {
        switch (this.f3387a) {
            case 0:
                ((COUIBottomSheetDialog) this.f3388b).lambda$setFrameRate$1(gVar, f2, f10);
                break;
            case 1:
                ((COUIPanelAdjustResizeHelperAfterR) this.f3388b).lambda$doMarginBottomAnim$0(gVar, f2, f10);
                break;
            case 2:
                p4.g gVar2 = (p4.g) this.f3388b;
                gVar2.getClass();
                float fMax = Math.max(0.0f, Math.min(1.0f, (f2 - 0.2f) / 0.8f));
                ViewGroup.LayoutParams layoutParams = gVar2.d.getLayoutParams();
                int i7 = gVar2.f8168h;
                layoutParams.width = (int) (((i7 + gVar2.f8162a) * fMax) + i7);
                float fMax2 = Math.max(0.0f, Math.min((0.6f - f2) / 0.6f, 1.0f));
                gVar2.f8164c.setAlpha(fMax2);
                if (fMax2 == 0.0f) {
                    gVar2.f8164c.setVisibility(8);
                } else {
                    gVar2.f8164c.setVisibility(0);
                }
                gVar2.requestLayout();
                gVar2.f8175p = f2;
                break;
            case 3:
                ((e) this.f3388b).m(f2 / 10000.0f);
                break;
            case 4:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) this.f3388b;
                Rect rect = cOUITouchRecyclerView.f3445l;
                float f11 = (rect.left + rect.right) / 2.0f;
                float f12 = (rect.top + rect.bottom) / 2.0f;
                Rect rect2 = cOUITouchRecyclerView.f3446m;
                float fSqrt = (float) Math.sqrt(Math.pow(((rect2.top + rect2.bottom) / 2.0f) - f12, 2.0d) + Math.pow(((rect2.left + rect2.right) / 2.0f) - f11, 2.0d));
                float fMax3 = Math.max(0.0f, Math.min(1.0f, fSqrt > 0.0f ? f2 / fSqrt : 1.0f));
                Rect rect3 = cOUITouchRecyclerView.f3443i;
                Rect rect4 = new Rect(rect3);
                int i10 = rect.left;
                int iRound = Math.round(((rect2.left - i10) * fMax3) + i10);
                int i11 = rect.top;
                int iRound2 = Math.round(((rect2.top - i11) * fMax3) + i11);
                int i12 = rect.right;
                int iRound3 = Math.round(((rect2.right - i12) * fMax3) + i12);
                int i13 = rect.bottom;
                rect3.set(iRound, iRound2, iRound3, Math.round(((rect2.bottom - i13) * fMax3) + i13));
                float f13 = cOUITouchRecyclerView.B;
                cOUITouchRecyclerView.A = okio.a.c(cOUITouchRecyclerView.C, f13, fMax3, f13);
                float f14 = cOUITouchRecyclerView.E;
                cOUITouchRecyclerView.D = okio.a.c(cOUITouchRecyclerView.F, f14, fMax3, f14);
                cOUITouchRecyclerView.D();
                cOUITouchRecyclerView.f3448o.setBounds(rect3);
                if (!cOUITouchRecyclerView.f3453t) {
                    cOUITouchRecyclerView.z();
                }
                rect4.union(rect3);
                cOUITouchRecyclerView.invalidate(rect4);
                break;
            case 5:
                ((y4.a) this.f3388b).b(f2);
                break;
            case 6:
                z3.a aVar = (z3.a) this.f3388b;
                aVar.f11043f = f2 / 10000.0f;
                aVar.h(aVar.f11046i);
                break;
            case 7:
                z3.a aVar2 = (z3.a) this.f3388b;
                aVar2.f11043f = f2 / 10000.0f;
                aVar2.h(aVar2.f11046i);
                break;
            case 8:
                z3.c cVar = (z3.c) this.f3388b;
                cVar.f11051f = ((f2 / 10000.0f) - 1.0f) * cVar.f11052g;
                cVar.h(cVar.j);
                break;
            default:
                z3.c cVar2 = (z3.c) this.f3388b;
                cVar2.f11051f = ((f2 / 10000.0f) - 1.0f) * cVar2.f11052g;
                cVar2.h(cVar2.j);
                break;
        }
    }
}
