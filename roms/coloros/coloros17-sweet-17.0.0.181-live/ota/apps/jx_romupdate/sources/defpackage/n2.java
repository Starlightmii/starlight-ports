package defpackage;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.AbsSeekBar;
import androidx.viewpager.widget.ViewPager;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class n2 implements lb {
    public static final int[] c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public Object a;
    public Object b;

    public n2() {
        this.a = new Object();
        this.b = new ConcurrentHashMap();
    }

    public void a(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.a;
        cf cfVarE = cf.e(absSeekBar.getContext(), attributeSet, c, i);
        Drawable drawableC = cfVarE.c(0);
        if (drawableC != null) {
            if (drawableC instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableC;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableE = e(animationDrawable.getFrame(i2), true);
                    drawableE.setLevel(10000);
                    animationDrawable2.addFrame(drawableE, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableC = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableC);
        }
        Drawable drawableC2 = cfVarE.c(1);
        if (drawableC2 != null) {
            absSeekBar.setProgressDrawable(e(drawableC2, false));
        }
        cfVarE.f();
    }

    @Override // defpackage.lb
    public ih b(View view, ih ihVar) {
        ViewPager viewPager = (ViewPager) this.b;
        WeakHashMap weakHashMap = ng.a;
        WindowInsets windowInsetsE = ihVar.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsE);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsE)) {
                ihVar = ih.f(windowInsetsOnApplyWindowInsets);
            }
        }
        if (ihVar.a.h()) {
            return ihVar;
        }
        Rect rect = (Rect) this.a;
        rect.left = ihVar.b();
        rect.top = ihVar.d();
        rect.right = ihVar.c();
        rect.bottom = ihVar.a();
        int childCount = viewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewPager.getChildAt(i);
            WindowInsets windowInsetsE2 = ihVar.e();
            ih ihVarF = (windowInsetsE2 == null || childAt.dispatchApplyWindowInsets(windowInsetsE2).equals(windowInsetsE2)) ? ihVar : ih.f(windowInsetsE2);
            rect.left = Math.min(ihVarF.b(), rect.left);
            rect.top = Math.min(ihVarF.d(), rect.top);
            rect.right = Math.min(ihVarF.c(), rect.right);
            rect.bottom = Math.min(ihVarF.a(), rect.bottom);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        bh bhVar = new bh(ihVar);
        bhVar.b(j8.a(i2, i3, i4, i5));
        return bhVar.a();
    }

    public void c(b1 b1Var) {
        je jeVar = (je) this.a;
        jeVar.a.onDestroyActionMode(jeVar.a(b1Var));
        h2 h2Var = (h2) this.b;
        if (h2Var.o != null) {
            h2Var.e.getDecorView().removeCallbacks(h2Var.p);
        }
        if (h2Var.n != null) {
            tg tgVar = h2Var.q;
            if (tgVar != null) {
                tgVar.b();
            }
            tg tgVarA = ng.a(h2Var.n);
            tgVarA.a(0.0f);
            h2Var.q = tgVarA;
            a2 a2Var = new a2(2);
            a2Var.e = this;
            VarHandle.storeStoreFence();
            tgVarA.d(a2Var);
        }
        h2Var.m = null;
        ViewGroup viewGroup = h2Var.t;
        WeakHashMap weakHashMap = ng.a;
        viewGroup.requestApplyInsets();
    }

    public boolean d(b1 b1Var, Menu menu) {
        ViewGroup viewGroup = ((h2) this.b).t;
        WeakHashMap weakHashMap = ng.a;
        viewGroup.requestApplyInsets();
        je jeVar = (je) this.a;
        ActionMode.Callback callback = jeVar.a;
        ke keVarA = jeVar.a(b1Var);
        yd ydVar = jeVar.d;
        Menu raVar = (Menu) ydVar.getOrDefault(menu, null);
        if (raVar == null) {
            raVar = new ra(jeVar.b, (le) menu);
            ydVar.put(menu, raVar);
        }
        return callback.onPrepareActionMode(keVarA, raVar);
    }

    public Drawable e(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.b) == null) {
                this.b = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = e(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
        }
        return layerDrawable2;
    }

    public n2(AbsSeekBar absSeekBar) {
        this.a = absSeekBar;
    }
}
