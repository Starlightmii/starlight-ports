package w7;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.poplist.COUITouchRecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f10153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f10154c;

    public /* synthetic */ e(View view, float f2, int i7) {
        this.f10152a = i7;
        this.f10154c = view;
        this.f10153b = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10152a) {
            case 0:
                ((LinearLayout) this.f10154c).setTranslationX(this.f10153b);
                break;
            case 1:
                this.f10154c.setTranslationX(this.f10153b);
                break;
            default:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) this.f10154c;
                if (cOUITouchRecyclerView.f3448o != null) {
                    cOUITouchRecyclerView.z();
                    l5.a aVar = cOUITouchRecyclerView.f3448o;
                    float f2 = this.f10153b * 10000.0f;
                    l5.h hVar = aVar.f6954e;
                    hVar.b();
                    hVar.f6998g.f(hVar.f6994b);
                    hVar.f6996e = f2;
                    hVar.f6995c = ((Integer) l5.h.j.evaluate(f2 / 10000.0f, 0, Integer.valueOf(hVar.d))).intValue();
                    Drawable drawable = hVar.f6999h;
                    if (drawable != null) {
                        drawable.invalidateSelf();
                    }
                    COUISwitch cOUISwitch = hVar.f7000i;
                    if (cOUISwitch != null) {
                        cOUISwitch.invalidate();
                    }
                    hVar.f6998g.j(f2);
                    hVar.f6998g.k(0.0f);
                    hVar.f6997f = Float.MAX_VALUE;
                    cOUITouchRecyclerView.f3454u = true;
                    break;
                }
                break;
        }
    }
}
