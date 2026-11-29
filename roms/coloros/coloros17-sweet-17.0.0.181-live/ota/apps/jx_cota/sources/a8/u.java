package a8;

import android.view.View;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.GuideActivity;
import java.util.ArrayList;
import r8.g0;
import x4.f0;

/* JADX INFO: loaded from: classes.dex */
public final class u implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f173c;

    public /* synthetic */ u(int i7, Object obj, Object obj2) {
        this.f171a = i7;
        this.f173c = obj;
        this.f172b = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        boolean z10;
        switch (this.f171a) {
            case 0:
                StringBuilder sb = new StringBuilder("viewCount:");
                GuideActivity guideActivity = (GuideActivity) this.f173c;
                sb.append(guideActivity.H.getChildCount());
                sb.append(",");
                ArrayList arrayList = ((f8.g) this.f172b).f5754b;
                sb.append(arrayList.size());
                g0.a("GuideActivity", sb.toString());
                if (arrayList.size() > guideActivity.H.getChildCount()) {
                    guideActivity.H.setBackgroundResource(R.drawable.pac_guid_content_bg);
                    guideActivity.I.getViewTreeObserver().addOnGlobalLayoutListener(new t(0, this));
                }
                guideActivity.H.removeOnLayoutChangeListener(this);
                break;
            case 1:
                x4.b0 b0Var = (x4.b0) this.f173c;
                f0 f0Var = b0Var.f10477c;
                if (f0Var != null) {
                    View view2 = (View) this.f172b;
                    x4.d0 d0Var = b0Var.f10478e;
                    x4.d0.b(d0Var, view2, f0Var);
                    if (b0Var.d && !(z10 = d0Var.f10509q) && i11 - i7 > 0) {
                        if (!z10) {
                            d0Var.f10509q = true;
                        }
                        boolean z11 = d0Var.f10509q;
                        break;
                    }
                }
                break;
            default:
                x4.c0 c0Var = (x4.c0) this.f173c;
                f0 f0Var2 = c0Var.f10487h;
                if (f0Var2 != null) {
                    x4.d0.b(c0Var.f10488i, (View) this.f172b, f0Var2);
                    break;
                }
                break;
        }
    }
}
