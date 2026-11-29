package kd;

import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FragmentBusy f10824b;

    public /* synthetic */ j(FragmentBusy fragmentBusy, int i9) {
        this.f10823a = i9;
        this.f10824b = fragmentBusy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int i9 = 0;
        int i10 = 1;
        switch (this.f10823a) {
            case 0:
                int i11 = FragmentBusy.N;
                this.f10824b.m0();
                break;
            case 1:
                FragmentBusy fragmentBusy = this.f10824b;
                if (!fragmentBusy.f8277y || (view = fragmentBusy.f8271r) == null || view.getVisibility() != 0) {
                    fragmentBusy.f8278z = false;
                    break;
                } else {
                    fragmentBusy.f8277y = false;
                    fragmentBusy.f8278z = false;
                    EntryActivity entryActivity = fragmentBusy.f8263b;
                    if (entryActivity != null && fragmentBusy.f8262a != null && n8.g.l1(entryActivity) && e9.a.C(fragmentBusy.f8262a) == ScreenUtil$ScreenType.SMALL) {
                        View view2 = fragmentBusy.f8267h;
                        if (view2 != null) {
                            l lVar = new l(fragmentBusy, i9);
                            ObjectAnimator objectAnimator = fragmentBusy.D;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                            }
                            if (view2.getLayerType() != 2) {
                                view2.setLayerType(2, null);
                            }
                            if (view2.isAttachedToWindow() && view2.getWidth() > 0 && view2.getHeight() > 0) {
                                view2.buildLayer();
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, view2.getAlpha(), 1.0f);
                            objectAnimatorOfFloat.setDuration(250L);
                            objectAnimatorOfFloat.setInterpolator(new com.coui.appcompat.animation.b(0));
                            objectAnimatorOfFloat.addListener(new m(fragmentBusy, view2, lVar, i10));
                            fragmentBusy.D = objectAnimatorOfFloat;
                            objectAnimatorOfFloat.start();
                        } else {
                            fragmentBusy.f8275v = false;
                            fragmentBusy.t0(4);
                            fragmentBusy.o0();
                        }
                        break;
                    } else {
                        l lVar2 = new l(fragmentBusy, i10);
                        View view3 = fragmentBusy.f8271r;
                        if (view3 != null) {
                            ObjectAnimator objectAnimator2 = fragmentBusy.D;
                            if (objectAnimator2 != null) {
                                objectAnimator2.cancel();
                            }
                            if (view3.getLayerType() != 2) {
                                view3.setLayerType(2, null);
                            }
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.ALPHA, view3.getAlpha(), 0.0f);
                            objectAnimatorOfFloat2.setDuration(300L);
                            objectAnimatorOfFloat2.setInterpolator(new com.coui.appcompat.animation.c());
                            objectAnimatorOfFloat2.addListener(new m(fragmentBusy, view3, lVar2, i9));
                            fragmentBusy.D = objectAnimatorOfFloat2;
                            objectAnimatorOfFloat2.start();
                            break;
                        }
                    }
                }
                break;
            case 2:
                int i12 = FragmentBusy.N;
                FragmentBusy fragmentBusy2 = this.f10824b;
                fragmentBusy2.getClass();
                n8.l.c("FragmentBusy", "loading fade out min delay elapsed");
                fragmentBusy2.B = true;
                fragmentBusy2.q0();
                break;
            case 3:
                int i13 = FragmentBusy.N;
                FragmentBusy fragmentBusy3 = this.f10824b;
                fragmentBusy3.getClass();
                n8.l.c("FragmentBusy", "wait WebView first content timeout, fade out loading");
                fragmentBusy3.A = true;
                fragmentBusy3.q0();
                break;
            case 4:
                FragmentBusy fragmentBusy4 = this.f10824b;
                if (fragmentBusy4.f8268i != null && !TextUtils.isEmpty(fragmentBusy4.C)) {
                    String str = fragmentBusy4.C;
                    fragmentBusy4.C = null;
                    fragmentBusy4.p0();
                    fragmentBusy4.f8268i.loadUrl(str);
                    aa.e eVar = fragmentBusy4.E;
                    if (eVar != null) {
                        eVar.sendEmptyMessageDelayed(1, 15000L);
                    }
                    break;
                }
                break;
            default:
                int i14 = FragmentBusy.N;
                this.f10824b.u0(false);
                break;
        }
    }
}
