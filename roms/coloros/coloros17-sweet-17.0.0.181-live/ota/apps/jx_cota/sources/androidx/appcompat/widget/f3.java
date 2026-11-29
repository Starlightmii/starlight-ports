package androidx.appcompat.widget;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f3 extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f738a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f3(Class cls, String str, int i7) {
        super(cls, str);
        this.f738a = i7;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f738a) {
            case 0:
                return Float.valueOf(((SwitchCompat) obj).f634z);
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return Float.valueOf(((View) obj).getTransitionAlpha());
            case 7:
                WeakHashMap weakHashMap = i0.o0.f6329a;
                return ((View) obj).getClipBounds();
            case 8:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 9:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 10:
                WeakHashMap weakHashMap2 = i0.o0.f6329a;
                return Float.valueOf(((View) obj).getPaddingStart());
            case 11:
                WeakHashMap weakHashMap3 = i0.o0.f6329a;
                return Float.valueOf(((View) obj).getPaddingEnd());
            case 12:
                return Float.valueOf(((s6.g) obj).f8997i);
            case 13:
                return Float.valueOf(((s6.g) obj).j);
            case 14:
                return Float.valueOf(((s6.k) obj).b());
            case 15:
                return Float.valueOf(((s6.o) obj).f9029i);
            default:
                return Float.valueOf(((s6.q) obj).j);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f738a) {
            case 0:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                androidx.transition.e eVar = (androidx.transition.e) obj;
                PointF pointF = (PointF) obj2;
                eVar.getClass();
                eVar.f2161a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                eVar.f2162b = iRound;
                int i7 = eVar.f2165f + 1;
                eVar.f2165f = i7;
                if (i7 == eVar.f2166g) {
                    int i10 = eVar.f2161a;
                    int i11 = eVar.f2163c;
                    int i12 = eVar.d;
                    f3 f3Var = androidx.transition.d0.f2160a;
                    eVar.f2164e.setLeftTopRightBottom(i10, iRound, i11, i12);
                    eVar.f2165f = 0;
                    eVar.f2166g = 0;
                }
                break;
            case 2:
                androidx.transition.e eVar2 = (androidx.transition.e) obj;
                PointF pointF2 = (PointF) obj2;
                eVar2.getClass();
                eVar2.f2163c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                eVar2.d = iRound2;
                int i13 = eVar2.f2166g + 1;
                eVar2.f2166g = i13;
                if (eVar2.f2165f == i13) {
                    int i14 = eVar2.f2161a;
                    int i15 = eVar2.f2162b;
                    int i16 = eVar2.f2163c;
                    f3 f3Var2 = androidx.transition.d0.f2160a;
                    eVar2.f2164e.setLeftTopRightBottom(i14, i15, i16, iRound2);
                    eVar2.f2165f = 0;
                    eVar2.f2166g = 0;
                }
                break;
            case 3:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int left = view.getLeft();
                int top = view.getTop();
                int iRound3 = Math.round(pointF3.x);
                int iRound4 = Math.round(pointF3.y);
                f3 f3Var3 = androidx.transition.d0.f2160a;
                view.setLeftTopRightBottom(left, top, iRound3, iRound4);
                break;
            case 4:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                int iRound5 = Math.round(pointF4.x);
                int iRound6 = Math.round(pointF4.y);
                int right = view2.getRight();
                int bottom = view2.getBottom();
                f3 f3Var4 = androidx.transition.d0.f2160a;
                view2.setLeftTopRightBottom(iRound5, iRound6, right, bottom);
                break;
            case 5:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound7 = Math.round(pointF5.x);
                int iRound8 = Math.round(pointF5.y);
                int width = view3.getWidth() + iRound7;
                int height = view3.getHeight() + iRound8;
                f3 f3Var5 = androidx.transition.d0.f2160a;
                view3.setLeftTopRightBottom(iRound7, iRound8, width, height);
                break;
            case 6:
                ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                break;
            case 7:
                WeakHashMap weakHashMap = i0.o0.f6329a;
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            case 8:
                View view4 = (View) obj;
                view4.getLayoutParams().width = ((Float) obj2).intValue();
                view4.requestLayout();
                break;
            case 9:
                View view5 = (View) obj;
                view5.getLayoutParams().height = ((Float) obj2).intValue();
                view5.requestLayout();
                break;
            case 10:
                View view6 = (View) obj;
                int iIntValue = ((Float) obj2).intValue();
                int paddingTop = view6.getPaddingTop();
                WeakHashMap weakHashMap2 = i0.o0.f6329a;
                view6.setPaddingRelative(iIntValue, paddingTop, view6.getPaddingEnd(), view6.getPaddingBottom());
                break;
            case 11:
                View view7 = (View) obj;
                WeakHashMap weakHashMap3 = i0.o0.f6329a;
                view7.setPaddingRelative(view7.getPaddingStart(), view7.getPaddingTop(), ((Float) obj2).intValue(), view7.getPaddingBottom());
                break;
            case 12:
                s6.g gVar = (s6.g) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                gVar.f8997i = fFloatValue;
                int i17 = (int) (5400.0f * fFloatValue);
                float f2 = fFloatValue * 1520.0f;
                float[] fArr = (float[]) gVar.f6865b;
                fArr[0] = (-20.0f) + f2;
                fArr[1] = f2;
                int i18 = 0;
                while (true) {
                    v0.a aVar = gVar.f8994f;
                    if (i18 >= 4) {
                        float f10 = fArr[0];
                        float f11 = fArr[1];
                        float f12 = ((f11 - f10) * gVar.j) + f10;
                        fArr[0] = f12;
                        fArr[0] = f12 / 360.0f;
                        fArr[1] = f11 / 360.0f;
                        for (int i19 = 0; i19 < 4; i19++) {
                            float f13 = (i17 - s6.g.f8990n[i19]) / 333;
                            if (f13 >= 0.0f && f13 <= 1.0f) {
                                int i20 = i19 + gVar.f8996h;
                                s6.h hVar = gVar.f8995g;
                                int[] iArr = hVar.f8980c;
                                int length = i20 % iArr.length;
                                ((int[]) gVar.f6866c)[0] = c6.b.a(aVar.getInterpolation(f13), Integer.valueOf(pa.e.c(iArr[length], ((s6.m) gVar.f6864a).j)), Integer.valueOf(pa.e.c(hVar.f8980c[(1 + length) % iArr.length], ((s6.m) gVar.f6864a).j))).intValue();
                                ((s6.m) gVar.f6864a).invalidateSelf();
                            }
                            break;
                        }
                        ((s6.m) gVar.f6864a).invalidateSelf();
                    } else {
                        float f14 = 667;
                        fArr[1] = (aVar.getInterpolation((i17 - s6.g.f8988l[i18]) / f14) * 250.0f) + fArr[1];
                        fArr[0] = (aVar.getInterpolation((i17 - s6.g.f8989m[i18]) / f14) * 250.0f) + fArr[0];
                        i18++;
                    }
                    break;
                }
                break;
            case 13:
                ((s6.g) obj).j = ((Float) obj2).floatValue();
                break;
            case 14:
                s6.k kVar = (s6.k) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (kVar.f9017h != fFloatValue2) {
                    kVar.f9017h = fFloatValue2;
                    kVar.invalidateSelf();
                }
                break;
            case 15:
                s6.o oVar = (s6.o) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                oVar.f9029i = fFloatValue3;
                float[] fArr2 = (float[]) oVar.f6865b;
                fArr2[0] = 0.0f;
                float f15 = ((int) (fFloatValue3 * 333.0f)) / 667;
                v0.a aVar2 = oVar.f9025e;
                float interpolation = aVar2.getInterpolation(f15);
                fArr2[2] = interpolation;
                fArr2[1] = interpolation;
                float interpolation2 = aVar2.getInterpolation(f15 + 0.49925038f);
                fArr2[4] = interpolation2;
                fArr2[3] = interpolation2;
                fArr2[5] = 1.0f;
                if (oVar.f9028h && interpolation2 < 1.0f) {
                    int[] iArr2 = (int[]) oVar.f6866c;
                    iArr2[2] = iArr2[1];
                    iArr2[1] = iArr2[0];
                    iArr2[0] = pa.e.c(oVar.f9026f.f8980c[oVar.f9027g], ((s6.m) oVar.f6864a).j);
                    oVar.f9028h = false;
                }
                ((s6.m) oVar.f6864a).invalidateSelf();
                break;
            default:
                s6.q qVar = (s6.q) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                qVar.j = fFloatValue4;
                int i21 = (int) (fFloatValue4 * 1800.0f);
                for (int i22 = 0; i22 < 4; i22++) {
                    ((float[]) qVar.f6865b)[i22] = Math.max(0.0f, Math.min(1.0f, qVar.f9036f[i22].getInterpolation((i21 - s6.q.f9033m[i22]) / s6.q.f9032l[i22])));
                }
                if (qVar.f9039i) {
                    Arrays.fill((int[]) qVar.f6866c, pa.e.c(qVar.f9037g.f8980c[qVar.f9038h], ((s6.m) qVar.f6864a).j));
                    qVar.f9039i = false;
                }
                ((s6.m) qVar.f6864a).invalidateSelf();
                break;
        }
    }
}
