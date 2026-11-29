package v;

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
    public b f9690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9692c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9697i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f9698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f9699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9703p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f9704q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f9705r;

    public e() {
        super(-2, -2);
        this.f9691b = false;
        this.f9692c = 0;
        this.d = 0;
        this.f9693e = -1;
        this.f9694f = -1;
        this.f9695g = 0;
        this.f9696h = 0;
        this.f9704q = new Rect();
    }

    public final boolean a(int i7) {
        if (i7 == 0) {
            return this.f9701n;
        }
        if (i7 != 1) {
            return false;
        }
        return this.f9702o;
    }

    public e(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f9691b = false;
        this.f9692c = 0;
        this.d = 0;
        this.f9693e = -1;
        this.f9694f = -1;
        this.f9695g = 0;
        this.f9696h = 0;
        this.f9704q = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CoordinatorLayout_Layout);
        this.f9692c = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
        this.f9694f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CoordinatorLayout_Layout_layout_anchor, -1);
        this.d = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
        this.f9693e = typedArrayObtainStyledAttributes.getInteger(R$styleable.CoordinatorLayout_Layout_layout_keyline, -1);
        this.f9695g = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
        this.f9696h = typedArrayObtainStyledAttributes.getInt(R$styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
        int i7 = R$styleable.CoordinatorLayout_Layout_layout_behavior;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i7);
        this.f9691b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(i7);
            String str = CoordinatorLayout.f1232u;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f1232u;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f1234w;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1233v);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e10) {
                    throw new RuntimeException(okio.a.k("Could not inflate Behavior subclass ", string), e10);
                }
            }
            this.f9690a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f9690a;
        if (bVar2 != null) {
            bVar2.onAttachedToLayoutParams(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f9691b = false;
        this.f9692c = 0;
        this.d = 0;
        this.f9693e = -1;
        this.f9694f = -1;
        this.f9695g = 0;
        this.f9696h = 0;
        this.f9704q = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f9691b = false;
        this.f9692c = 0;
        this.d = 0;
        this.f9693e = -1;
        this.f9694f = -1;
        this.f9695g = 0;
        this.f9696h = 0;
        this.f9704q = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f9691b = false;
        this.f9692c = 0;
        this.d = 0;
        this.f9693e = -1;
        this.f9694f = -1;
        this.f9695g = 0;
        this.f9696h = 0;
        this.f9704q = new Rect();
    }
}
