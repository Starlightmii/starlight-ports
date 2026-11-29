package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class u1 {
    public Object b;
    public Object d;
    public Object e;
    public int a = -1;
    public Object c = l2.a();

    public u1(View view) {
        this.b = view;
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((af) this.d) != null) {
                if (((af) this.e) == null) {
                    this.e = new af();
                }
                af afVar = (af) this.e;
                afVar.a = null;
                afVar.d = false;
                afVar.b = null;
                afVar.c = false;
                WeakHashMap weakHashMap = ng.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    afVar.d = true;
                    afVar.a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    afVar.c = true;
                    afVar.b = backgroundTintMode;
                }
                if (afVar.d || afVar.c) {
                    l2.d(background, afVar, view.getDrawableState());
                    return;
                }
            }
            af afVar2 = (af) this.d;
            if (afVar2 != null) {
                l2.d(background, afVar2, view.getDrawableState());
            }
        }
    }

    public ad b() throws cd {
        ad adVar = (ad) ((HashMap) this.d).get("TEST_SCENE_1");
        if (adVar != null) {
            return adVar;
        }
        throw new cd();
    }

    public void c(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListF;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = ac.B;
        cf cfVarE = cf.e(context, attributeSet, iArr, i);
        TypedArray typedArray = cfVarE.b;
        View view2 = (View) this.b;
        Context context2 = view2.getContext();
        TypedArray typedArray2 = cfVarE.b;
        WeakHashMap weakHashMap = ng.a;
        mg.a(view2, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                l2 l2Var = (l2) this.c;
                Context context3 = view.getContext();
                int i2 = this.a;
                synchronized (l2Var) {
                    colorStateListF = l2Var.a.f(context3, i2);
                }
                if (colorStateListF != null) {
                    f(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(cfVarE.a(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(d6.c(typedArray.getInt(2, -1), null));
            }
            cfVarE.f();
        } catch (Throwable th) {
            cfVarE.f();
            throw th;
        }
    }

    public void d() {
        this.a = -1;
        f(null);
        a();
    }

    public void e(int i) {
        ColorStateList colorStateListF;
        this.a = i;
        l2 l2Var = (l2) this.c;
        if (l2Var != null) {
            Context context = ((View) this.b).getContext();
            synchronized (l2Var) {
                colorStateListF = l2Var.a.f(context, i);
            }
        } else {
            colorStateListF = null;
        }
        f(colorStateListF);
        a();
    }

    public void f(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((af) this.d) == null) {
                this.d = new af();
            }
            af afVar = (af) this.d;
            afVar.a = colorStateList;
            afVar.d = true;
        } else {
            this.d = null;
        }
        a();
    }
}
