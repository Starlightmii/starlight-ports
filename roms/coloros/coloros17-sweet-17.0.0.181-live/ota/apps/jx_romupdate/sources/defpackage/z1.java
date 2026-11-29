package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.oplus.romupdate.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements lb, na {
    public final /* synthetic */ int a;
    public /* synthetic */ h2 b;

    public /* synthetic */ z1(int i) {
        this.a = i;
    }

    @Override // defpackage.na
    public void a(ba baVar, boolean z) {
        g2 g2Var;
        switch (this.a) {
            case 2:
                this.b.l(baVar);
                break;
            default:
                h2 h2Var = this.b;
                ba baVarK = baVar.k();
                int i = 0;
                boolean z2 = baVarK != baVar;
                if (z2) {
                    baVar = baVarK;
                }
                g2[] g2VarArr = h2Var.E;
                int length = g2VarArr != null ? g2VarArr.length : 0;
                while (true) {
                    if (i >= length) {
                        g2Var = null;
                    } else {
                        g2Var = g2VarArr[i];
                        if (g2Var == null || g2Var.h != baVar) {
                            i++;
                        }
                    }
                }
                if (g2Var != null) {
                    if (!z2) {
                        h2Var.m(g2Var, z);
                    } else {
                        h2Var.k(g2Var.a, g2Var, baVarK);
                        h2Var.m(g2Var, true);
                    }
                }
                break;
        }
    }

    @Override // defpackage.lb
    public ih b(View view, ih ihVar) {
        boolean z;
        ih ihVarA;
        boolean z2;
        int iD = ihVar.d();
        h2 h2Var = this.b;
        Context context = h2Var.d;
        int iD2 = ihVar.d();
        ActionBarContextView actionBarContextView = h2Var.n;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h2Var.n.getLayoutParams();
            boolean z3 = true;
            if (h2Var.n.isShown()) {
                if (h2Var.V == null) {
                    h2Var.V = new Rect();
                    h2Var.W = new Rect();
                }
                Rect rect = h2Var.V;
                Rect rect2 = h2Var.W;
                rect.set(ihVar.b(), ihVar.d(), ihVar.c(), ihVar.a());
                ViewGroup viewGroup = h2Var.t;
                Method method = wg.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = h2Var.t;
                WeakHashMap weakHashMap = ng.a;
                ih ihVarF = ih.f(lg.a(viewGroup2));
                int iB = ihVarF.b();
                int iC = ihVarF.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || h2Var.v != null) {
                    View view2 = h2Var.v;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            h2Var.v.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    h2Var.v = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    h2Var.t.addView(h2Var.v, -1, layoutParams);
                }
                View view4 = h2Var.v;
                z3 = view4 != null;
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = h2Var.v;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & CpioConstants.C_ISCHR) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!h2Var.A && z3) {
                    iD2 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                h2Var.n.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = h2Var.v;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        if (iD != iD2) {
            int iB2 = ihVar.b();
            int iC2 = ihVar.c();
            int iA = ihVar.a();
            bh bhVar = new bh(ihVar);
            bhVar.b(j8.a(iB2, iD2, iC2, iA));
            ihVarA = bhVar.a();
        } else {
            ihVarA = ihVar;
        }
        WeakHashMap weakHashMap2 = ng.a;
        WindowInsets windowInsetsE = ihVarA.e();
        if (windowInsetsE == null) {
            return ihVarA;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsE);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsetsE) ? ih.f(windowInsetsOnApplyWindowInsets) : ihVarA;
    }

    @Override // defpackage.na
    public boolean e(ba baVar) {
        Window.Callback callback;
        switch (this.a) {
            case 2:
                Window.Callback callback2 = this.b.e.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, baVar);
                }
                break;
            default:
                h2 h2Var = this.b;
                if (baVar == baVar.k() && h2Var.y && (callback = h2Var.e.getCallback()) != null && !h2Var.K) {
                    callback.onMenuOpened(108, baVar);
                }
                break;
        }
        return true;
    }
}
