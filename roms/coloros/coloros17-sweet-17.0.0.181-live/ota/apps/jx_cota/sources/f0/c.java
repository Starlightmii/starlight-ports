package f0;

import android.content.IntentFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.provider.Settings;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.f0;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.fragment.app.FragmentActivity;
import b4.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import r8.y;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5639c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5641f;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i7) {
        this.f5637a = i7;
        this.f5638b = obj;
        this.f5639c = obj2;
        this.d = obj3;
        this.f5640e = obj4;
        this.f5641f = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, i6.e] */
    public void a(Canvas canvas) {
        Canvas canvas2;
        i6.d dVar = (i6.d) this.f5640e;
        boolean z10 = dVar == null || dVar.f6388c == Float.MAX_VALUE;
        Paint paint = (Paint) this.d;
        ?? r5 = (ViewGroup) this.f5638b;
        View view = (View) this.f5639c;
        if (z10) {
            r5.e(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                float width = view.getWidth();
                float height = view.getHeight();
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, width, height, paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r5.e(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                float width2 = view.getWidth();
                float height2 = view.getHeight();
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, width2, height2, paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = (Drawable) this.f5641f;
        if (drawable == null || ((i6.d) this.f5640e) == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = ((i6.d) this.f5640e).f6386a - (bounds.width() / 2.0f);
        float fHeight = ((i6.d) this.f5640e).f6387b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        ((Drawable) this.f5641f).draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    public i6.d b() {
        i6.d dVar = (i6.d) this.f5640e;
        if (dVar == null) {
            return null;
        }
        i6.d dVar2 = new i6.d(dVar);
        if (dVar2.f6388c == Float.MAX_VALUE) {
            float f2 = dVar2.f6386a;
            float f10 = dVar2.f6387b;
            View view = (View) this.f5639c;
            dVar2.f6388c = b0.o(f2, f10, view.getWidth(), view.getHeight());
        }
        return dVar2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, i6.e] */
    public boolean c() {
        if (((ViewGroup) this.f5638b).h()) {
            i6.d dVar = (i6.d) this.f5640e;
            if (dVar == null || dVar.f6388c == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    public void d() {
        f0 f0Var = (f0) this.f5641f;
        IntentFilter intentFilter = (IntentFilter) this.d;
        FragmentActivity fragmentActivity = (FragmentActivity) this.f5639c;
        fragmentActivity.registerReceiver(f0Var, intentFilter, 2);
        this.f5640e = new n0.a(this);
        fragmentActivity.getContentResolver().registerContentObserver(Settings.Global.getUriFor("mobile_data"), false, (n0.a) this.f5640e);
    }

    public void e(Drawable drawable) {
        this.f5641f = drawable;
        ((View) this.f5639c).invalidate();
    }

    public void f(int i7) {
        ((Paint) this.d).setColor(i7);
        ((View) this.f5639c).invalidate();
    }

    public void g(i6.d dVar) {
        View view = (View) this.f5639c;
        if (dVar == null) {
            this.f5640e = null;
        } else {
            i6.d dVar2 = (i6.d) this.f5640e;
            if (dVar2 == null) {
                this.f5640e = new i6.d(dVar);
            } else {
                float f2 = dVar.f6386a;
                float f10 = dVar.f6387b;
                float f11 = dVar.f6388c;
                dVar2.f6386a = f2;
                dVar2.f6387b = f10;
                dVar2.f6388c = f11;
            }
            if (dVar.f6388c + 1.0E-4f >= b0.o(dVar.f6386a, dVar.f6387b, view.getWidth(), view.getHeight())) {
                ((i6.d) this.f5640e).f6388c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }

    public String toString() {
        switch (this.f5637a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f5638b) + ", mProviderPackage: " + ((String) this.f5639c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                int i7 = 0;
                while (true) {
                    List list = (List) this.f5641f;
                    if (i7 >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i7);
                    for (int i10 = 0; i10 < list2.size(); i10++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i10), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i7++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public c(View view, Runnable runnable) {
        this.f5637a = 5;
        this.f5638b = view;
        this.f5639c = runnable;
        this.f5640e = new bb.c(this, Looper.getMainLooper(), 2);
        this.d = new n1.d(view.getContext(), new o5.b(this));
        view.setOnTouchListener(new s(2, this));
    }

    public c(Drawable.Callback callback, int i7) {
        this.f5637a = i7;
        switch (i7) {
            case 3:
                this.f5639c = new x1.i(10);
                this.d = new HashMap();
                this.f5640e = new HashMap();
                this.f5638b = ".ttf";
                if (!(callback instanceof View)) {
                    u7.c.b("EffectiveAnimationDrawable must be inside of a view for images to work.");
                    this.f5641f = null;
                } else {
                    this.f5641f = ((View) callback).getContext().getAssets();
                }
                break;
            default:
                this.f5639c = new y(7, false);
                this.d = new HashMap();
                this.f5640e = new HashMap();
                this.f5638b = ".ttf";
                if (!(callback instanceof View)) {
                    q1.b.b("LottieDrawable must be inside of a view for images to work.");
                    this.f5641f = null;
                } else {
                    this.f5641f = ((View) callback).getContext().getAssets();
                }
                break;
        }
    }

    public c(MotionLayout motionLayout) {
        this.f5637a = 8;
        this.f5639c = new ArrayList();
        this.f5641f = new ArrayList();
        this.f5638b = motionLayout;
    }

    public c(FragmentActivity fragmentActivity) {
        this.f5637a = 6;
        this.f5641f = new f0(2, this);
        this.f5639c = fragmentActivity;
        this.d = new IntentFilter("android.intent.action.SIM_STATE_CHANGED");
    }

    public c(String str, String str2, String str3, List list) {
        this.f5637a = 0;
        str.getClass();
        this.f5638b = str;
        str2.getClass();
        this.f5639c = str2;
        this.d = str3;
        list.getClass();
        this.f5641f = list;
        this.f5640e = str + "-" + str2 + "-" + str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(i6.e eVar) {
        this.f5637a = 2;
        this.f5638b = (ViewGroup) eVar;
        View view = (View) eVar;
        this.f5639c = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(0);
    }
}
