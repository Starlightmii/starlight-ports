package androidx.recyclerview.widget;

import com.coui.appcompat.couiswitch.COUISwitch;

/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.dynamicanimation.animation.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2101a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(String str, int i9) {
        super(str);
        this.f2101a = i9;
    }

    @Override // androidx.dynamicanimation.animation.g
    public final float getValue(Object obj) {
        switch (this.f2101a) {
            case 0:
                return ((h) obj).f2114e;
            case 1:
                com.coui.appcompat.indicator.d dVar = (com.coui.appcompat.indicator.d) obj;
                return dVar.f3695q + dVar.f3696r;
            case 2:
                com.coui.appcompat.indicator.h hVar = (com.coui.appcompat.indicator.h) obj;
                return hVar.f3722q + hVar.f3723r;
            case 3:
                return ((com.coui.appcompat.progressbar.i) obj).f4481k;
            case 4:
                return ((e6.i) obj).f8665u * 10000.0f;
            case 5:
                r2.c object = (r2.c) obj;
                kotlin.jvm.internal.j.g(object, "object");
                return object.f12724j;
            case 6:
                r2.c object2 = (r2.c) obj;
                kotlin.jvm.internal.j.g(object2, "object");
                return object2.f12725k;
            case 7:
                r2.c object3 = (r2.c) obj;
                kotlin.jvm.internal.j.g(object3, "object");
                return object3.f12722h;
            case 8:
                return ((s2.h) obj).f12962e;
            default:
                return ((COUISwitch) obj).B0;
        }
    }

    @Override // androidx.dynamicanimation.animation.g
    public final void setValue(Object obj, float f3) {
        float f10;
        int i9 = 0;
        switch (this.f2101a) {
            case 0:
                h hVar = (h) obj;
                hVar.f2114e = (int) f3;
                if (hVar.f2119j != -1) {
                    while (true) {
                        COUIRecyclerView cOUIRecyclerView = hVar.f2113b;
                        if (i9 < cOUIRecyclerView.getItemDecorationCount()) {
                            b1 itemDecorationAt = cOUIRecyclerView.getItemDecorationAt(i9);
                            if (itemDecorationAt instanceof com.coui.appcompat.preference.t) {
                                com.coui.appcompat.preference.t tVar = (com.coui.appcompat.preference.t) itemDecorationAt;
                                tVar.d = hVar.f2119j;
                                tVar.f4332e = hVar.f2114e;
                                cOUIRecyclerView.invalidate();
                            }
                            i9++;
                        }
                    }
                }
                break;
            case 1:
                int iFloor = (int) Math.floor(f3);
                ((com.coui.appcompat.indicator.d) obj).a(f3 - iFloor, iFloor);
                break;
            case 2:
                int iFloor2 = (int) Math.floor(f3);
                ((com.coui.appcompat.indicator.h) obj).a(f3 - iFloor2, iFloor2);
                break;
            case 3:
                com.coui.appcompat.progressbar.i iVar = (com.coui.appcompat.progressbar.i) obj;
                iVar.f4481k = f3;
                iVar.invalidateSelf();
                com.coui.appcompat.animation.c cVar = com.coui.appcompat.progressbar.i.V;
                break;
            case 4:
                e6.i iVar2 = (e6.i) obj;
                iVar2.f8665u = f3 / 10000.0f;
                iVar2.invalidateSelf();
                break;
            case 5:
                r2.c object = (r2.c) obj;
                kotlin.jvm.internal.j.g(object, "object");
                object.f12724j = f3;
                float f11 = object.f12725k;
                r2.e eVar = object.f12718b;
                float[] fArr = eVar.d;
                fArr[0] = f3;
                fArr[1] = f11;
                eVar.f12750n = true;
                r2.d this$0 = (r2.d) object.f12717a.f2436b;
                kotlin.jvm.internal.j.g(this$0, "this$0");
                this$0.f12738g = true;
                this$0.invalidateSelf();
                break;
            case 6:
                r2.c object2 = (r2.c) obj;
                kotlin.jvm.internal.j.g(object2, "object");
                object2.f12725k = f3;
                float f12 = object2.f12724j;
                r2.e eVar2 = object2.f12718b;
                float[] fArr2 = eVar2.d;
                fArr2[0] = f12;
                fArr2[1] = f3;
                eVar2.f12750n = true;
                r2.d this$1 = (r2.d) object2.f12717a.f2436b;
                kotlin.jvm.internal.j.g(this$1, "this$0");
                this$1.f12738g = true;
                this$1.invalidateSelf();
                break;
            case 7:
                r2.c object3 = (r2.c) obj;
                kotlin.jvm.internal.j.g(object3, "object");
                object3.b(f3);
                break;
            case 8:
                ((s2.h) obj).c(f3);
                break;
            default:
                COUISwitch cOUISwitch = (COUISwitch) obj;
                cOUISwitch.setCircleTranslation((int) f3);
                int i10 = cOUISwitch.C0;
                if (i10 > 0) {
                    f10 = f3 / i10;
                    if (cOUISwitch.k()) {
                        f10 = 1.0f - f10;
                    }
                } else {
                    f10 = 0.0f;
                }
                cOUISwitch.setCircleScaleX(f10 < 0.34725848f ? ((f10 / 0.34725848f) * 0.29999995f) + 1.0f : 1.3f - (((f10 - 0.34725848f) / 0.65274155f) * 0.29999995f));
                if (i10 > 0) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, f10));
                    cOUISwitch.setInnerCircleAlpha(1.0f - fMax);
                    cOUISwitch.setBarColor(u.a.b(cOUISwitch.R0, cOUISwitch.Q0, fMax));
                }
                break;
        }
    }
}
