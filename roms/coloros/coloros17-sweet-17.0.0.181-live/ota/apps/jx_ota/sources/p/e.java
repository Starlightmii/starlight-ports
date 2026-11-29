package p;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.R$styleable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f12474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12475b;
    public final int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f12482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f12483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12487p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f12488q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f12489r;

    public e() {
        super(-2, -2);
        this.f12475b = false;
        this.c = 0;
        this.d = 0;
        this.f12476e = -1;
        this.f12477f = -1;
        this.f12478g = 0;
        this.f12479h = 0;
        this.f12488q = new Rect();
    }

    public final boolean a(int i9) {
        if (i9 == 0) {
            return this.f12485n;
        }
        if (i9 != 1) {
            return false;
        }
        return this.f12486o;
    }

    public e(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f12475b = false;
        this.c = 0;
        this.d = 0;
        this.f12476e = -1;
        this.f12477f = -1;
        this.f12478g = 0;
        this.f12479h = 0;
        this.f12488q = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout_Layout);
        this.c = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
        this.f12477f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_Layout_layout_anchor, -1);
        this.d = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
        this.f12476e = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_keyline, -1);
        this.f12478g = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
        this.f12479h = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
        int i9 = R$styleable.CoordinatorLayout_Layout_layout_behavior;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i9);
        this.f12475b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(i9);
            String str = CoordinatorLayout.A;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.A;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.C;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.B);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e3) {
                    throw new RuntimeException(androidx.view.e.D("Could not inflate Behavior subclass ", string), e3);
                }
            }
            this.f12474a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f12474a;
        if (bVar2 != null) {
            bVar2.onAttachedToLayoutParams(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f12475b = false;
        this.c = 0;
        this.d = 0;
        this.f12476e = -1;
        this.f12477f = -1;
        this.f12478g = 0;
        this.f12479h = 0;
        this.f12488q = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f12475b = false;
        this.c = 0;
        this.d = 0;
        this.f12476e = -1;
        this.f12477f = -1;
        this.f12478g = 0;
        this.f12479h = 0;
        this.f12488q = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f12475b = false;
        this.c = 0;
        this.d = 0;
        this.f12476e = -1;
        this.f12477f = -1;
        this.f12478g = 0;
        this.f12479h = 0;
        this.f12488q = new Rect();
    }
}
