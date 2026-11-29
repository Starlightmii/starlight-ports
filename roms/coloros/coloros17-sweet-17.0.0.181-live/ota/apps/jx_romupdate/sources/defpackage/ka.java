package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.oplus.romupdate.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ka {
    public final Context a;
    public final ba b;
    public final boolean c;
    public final int d;
    public View e;
    public int f = 8388611;
    public boolean g;
    public na h;
    public ia i;
    public PopupWindow.OnDismissListener j;
    public final ja k;

    public ka(Context context, ba baVar, View view, boolean z, int i, int i2) {
        ja jaVar = new ja();
        jaVar.a = this;
        VarHandle.storeStoreFence();
        this.k = jaVar;
        this.a = context;
        this.b = baVar;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ia a() {
        ia iaVar;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            View view = this.e;
            int i = 1;
            int i2 = 0;
            ba baVar = this.b;
            boolean z = this.c;
            int i3 = this.d;
            if (iMin >= dimensionPixelSize) {
                t4 t4Var = new t4();
                t4Var.g = new ArrayList();
                t4Var.h = new ArrayList();
                e1 e1Var = new e1(3);
                e1Var.b = t4Var;
                VarHandle.storeStoreFence();
                t4Var.i = e1Var;
                q4 q4Var = new q4(i2);
                q4Var.b = t4Var;
                VarHandle.storeStoreFence();
                t4Var.j = q4Var;
                g0 g0Var = new g0(1);
                g0Var.b = t4Var;
                VarHandle.storeStoreFence();
                t4Var.k = g0Var;
                t4Var.l = 0;
                t4Var.m = 0;
                t4Var.b = context;
                t4Var.n = view;
                t4Var.d = i3;
                t4Var.e = z;
                t4Var.u = false;
                WeakHashMap weakHashMap = ng.a;
                t4Var.p = view.getLayoutDirection() == 1 ? 0 : 1;
                Resources resources = context.getResources();
                t4Var.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
                t4Var.f = new Handler();
                VarHandle.storeStoreFence();
                iaVar = t4Var;
            } else {
                fe feVar = new fe();
                e1 e1Var2 = new e1(4);
                e1Var2.b = feVar;
                VarHandle.storeStoreFence();
                feVar.i = e1Var2;
                q4 q4Var2 = new q4(i);
                q4Var2.b = feVar;
                VarHandle.storeStoreFence();
                feVar.j = q4Var2;
                feVar.s = 0;
                feVar.b = context;
                feVar.c = baVar;
                feVar.e = z;
                feVar.d = new y9(baVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
                feVar.g = i3;
                Resources resources2 = context.getResources();
                feVar.f = Math.max(resources2.getDisplayMetrics().widthPixels / 2, resources2.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
                feVar.l = view;
                feVar.h = new ma(context, null, i3, 0);
                baVar.b(feVar, context);
                VarHandle.storeStoreFence();
                iaVar = feVar;
            }
            iaVar.l(baVar);
            iaVar.r(this.k);
            iaVar.n(this.e);
            iaVar.e(this.h);
            iaVar.o(this.g);
            iaVar.p(this.f);
            this.i = iaVar;
        }
        return this.i;
    }

    public final boolean b() {
        ia iaVar = this.i;
        return iaVar != null && iaVar.b();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        ia iaVarA = a();
        iaVarA.s(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = ng.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            iaVarA.q(i);
            iaVarA.t(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            iaVarA.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        iaVarA.d();
    }
}
