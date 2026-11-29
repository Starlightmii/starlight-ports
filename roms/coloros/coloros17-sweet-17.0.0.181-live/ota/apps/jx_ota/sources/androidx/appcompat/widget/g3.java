package androidx.appcompat.widget;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f775a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3(Class cls, String str, int i9) {
        super(cls, str);
        this.f775a = i9;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f775a) {
            case 0:
                return Float.valueOf(((SwitchCompat) obj).F);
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
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                return androidx.core.view.g0.a((View) obj);
            case 8:
                return Float.valueOf(((e6.g) obj).f8655i);
            case 9:
                return Float.valueOf(((e6.g) obj).f8656j);
            case 10:
                return Float.valueOf(((e6.k) obj).b());
            case 11:
                return Float.valueOf(((e6.o) obj).f8688i);
            case 12:
                return Float.valueOf(((e6.q) obj).f8699j);
            case 13:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 14:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 15:
                WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                return Float.valueOf(androidx.core.view.f0.f((View) obj));
            default:
                WeakHashMap weakHashMap3 = androidx.core.view.t0.f1408a;
                return Float.valueOf(androidx.core.view.f0.e((View) obj));
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f775a) {
            case 0:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                androidx.transition.e eVar = (androidx.transition.e) obj;
                PointF pointF = (PointF) obj2;
                eVar.getClass();
                eVar.f2299a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                eVar.f2300b = iRound;
                int i9 = eVar.f2302f + 1;
                eVar.f2302f = i9;
                if (i9 == eVar.f2303g) {
                    int i10 = eVar.f2299a;
                    int i11 = eVar.c;
                    int i12 = eVar.d;
                    g3 g3Var = androidx.transition.y.f2333a;
                    eVar.f2301e.setLeftTopRightBottom(i10, iRound, i11, i12);
                    eVar.f2302f = 0;
                    eVar.f2303g = 0;
                }
                break;
            case 2:
                androidx.transition.e eVar2 = (androidx.transition.e) obj;
                PointF pointF2 = (PointF) obj2;
                eVar2.getClass();
                eVar2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                eVar2.d = iRound2;
                int i13 = eVar2.f2303g + 1;
                eVar2.f2303g = i13;
                if (eVar2.f2302f == i13) {
                    int i14 = eVar2.f2299a;
                    int i15 = eVar2.f2300b;
                    int i16 = eVar2.c;
                    g3 g3Var2 = androidx.transition.y.f2333a;
                    eVar2.f2301e.setLeftTopRightBottom(i14, i15, i16, iRound2);
                    eVar2.f2302f = 0;
                    eVar2.f2303g = 0;
                }
                break;
            case 3:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int left = view.getLeft();
                int top = view.getTop();
                int iRound3 = Math.round(pointF3.x);
                int iRound4 = Math.round(pointF3.y);
                g3 g3Var3 = androidx.transition.y.f2333a;
                view.setLeftTopRightBottom(left, top, iRound3, iRound4);
                break;
            case 4:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                int iRound5 = Math.round(pointF4.x);
                int iRound6 = Math.round(pointF4.y);
                int right = view2.getRight();
                int bottom = view2.getBottom();
                g3 g3Var4 = androidx.transition.y.f2333a;
                view2.setLeftTopRightBottom(iRound5, iRound6, right, bottom);
                break;
            case 5:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound7 = Math.round(pointF5.x);
                int iRound8 = Math.round(pointF5.y);
                int width = view3.getWidth() + iRound7;
                int height = view3.getHeight() + iRound8;
                g3 g3Var5 = androidx.transition.y.f2333a;
                view3.setLeftTopRightBottom(iRound7, iRound8, width, height);
                break;
            case 6:
                ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                break;
            case 7:
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                androidx.core.view.g0.c((View) obj, (Rect) obj2);
                break;
            case 8:
                e6.g gVar = (e6.g) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                gVar.f8655i = fFloatValue;
                int i17 = (int) (5400.0f * fFloatValue);
                float f3 = fFloatValue * 1520.0f;
                float[] fArr = (float[]) gVar.f2751b;
                fArr[0] = (-20.0f) + f3;
                fArr[1] = f3;
                int i18 = 0;
                while (true) {
                    g0.a aVar = gVar.f8652f;
                    if (i18 >= 4) {
                        float f10 = fArr[0];
                        float f11 = fArr[1];
                        float f12 = ((f11 - f10) * gVar.f8656j) + f10;
                        fArr[0] = f12;
                        fArr[0] = f12 / 360.0f;
                        fArr[1] = f11 / 360.0f;
                        for (int i19 = 0; i19 < 4; i19++) {
                            float f13 = (i17 - e6.g.f8648n[i19]) / 333;
                            if (f13 >= 0.0f && f13 <= 1.0f) {
                                int i20 = i19 + gVar.f8654h;
                                e6.h hVar = gVar.f8653g;
                                int[] iArr = hVar.c;
                                int length = i20 % iArr.length;
                                ((int[]) gVar.c)[0] = n5.b.a(aVar.getInterpolation(f13), Integer.valueOf(e9.a.g(iArr[length], ((e6.m) gVar.f2750a).f8677j)), Integer.valueOf(e9.a.g(hVar.c[(1 + length) % iArr.length], ((e6.m) gVar.f2750a).f8677j))).intValue();
                                ((e6.m) gVar.f2750a).invalidateSelf();
                            }
                            break;
                        }
                        ((e6.m) gVar.f2750a).invalidateSelf();
                    } else {
                        float f14 = 667;
                        fArr[1] = (aVar.getInterpolation((i17 - e6.g.f8646l[i18]) / f14) * 250.0f) + fArr[1];
                        fArr[0] = (aVar.getInterpolation((i17 - e6.g.f8647m[i18]) / f14) * 250.0f) + fArr[0];
                        i18++;
                    }
                    break;
                }
                break;
            case 9:
                ((e6.g) obj).f8656j = ((Float) obj2).floatValue();
                break;
            case 10:
                e6.k kVar = (e6.k) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (kVar.f8675h != fFloatValue2) {
                    kVar.f8675h = fFloatValue2;
                    kVar.invalidateSelf();
                }
                break;
            case 11:
                e6.o oVar = (e6.o) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                oVar.f8688i = fFloatValue3;
                float[] fArr2 = (float[]) oVar.f2751b;
                fArr2[0] = 0.0f;
                float f15 = ((int) (fFloatValue3 * 333.0f)) / 667;
                g0.a aVar2 = oVar.f8684e;
                float interpolation = aVar2.getInterpolation(f15);
                fArr2[2] = interpolation;
                fArr2[1] = interpolation;
                float interpolation2 = aVar2.getInterpolation(f15 + 0.49925038f);
                fArr2[4] = interpolation2;
                fArr2[3] = interpolation2;
                fArr2[5] = 1.0f;
                if (oVar.f8687h && interpolation2 < 1.0f) {
                    int[] iArr2 = (int[]) oVar.c;
                    iArr2[2] = iArr2[1];
                    iArr2[1] = iArr2[0];
                    iArr2[0] = e9.a.g(oVar.f8685f.c[oVar.f8686g], ((e6.m) oVar.f2750a).f8677j);
                    oVar.f8687h = false;
                }
                ((e6.m) oVar.f2750a).invalidateSelf();
                break;
            case 12:
                e6.q qVar = (e6.q) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                qVar.f8699j = fFloatValue4;
                int i21 = (int) (fFloatValue4 * 1800.0f);
                for (int i22 = 0; i22 < 4; i22++) {
                    ((float[]) qVar.f2751b)[i22] = Math.max(0.0f, Math.min(1.0f, qVar.f8695f[i22].getInterpolation((i21 - e6.q.f8692m[i22]) / e6.q.f8691l[i22])));
                }
                if (qVar.f8698i) {
                    Arrays.fill((int[]) qVar.c, e9.a.g(qVar.f8696g.c[qVar.f8697h], ((e6.m) qVar.f2750a).f8677j));
                    qVar.f8698i = false;
                }
                ((e6.m) qVar.f2750a).invalidateSelf();
                break;
            case 13:
                View view4 = (View) obj;
                view4.getLayoutParams().width = ((Float) obj2).intValue();
                view4.requestLayout();
                break;
            case 14:
                View view5 = (View) obj;
                view5.getLayoutParams().height = ((Float) obj2).intValue();
                view5.requestLayout();
                break;
            case 15:
                View view6 = (View) obj;
                int iIntValue = ((Float) obj2).intValue();
                int paddingTop = view6.getPaddingTop();
                WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                androidx.core.view.f0.k(view6, iIntValue, paddingTop, androidx.core.view.f0.e(view6), view6.getPaddingBottom());
                break;
            default:
                View view7 = (View) obj;
                WeakHashMap weakHashMap3 = androidx.core.view.t0.f1408a;
                androidx.core.view.f0.k(view7, androidx.core.view.f0.f(view7), view7.getPaddingTop(), ((Float) obj2).intValue(), view7.getPaddingBottom());
                break;
        }
    }
}
