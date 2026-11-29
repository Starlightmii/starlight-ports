package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final boolean G;
    public final f H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f452b;
    public final Window c;
    public CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f456h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Button f458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Message f460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Button f461m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f462n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Message f463o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Button f464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f465q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Message f466r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public NestedScrollView f467s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f469u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageView f470v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f471w;
    public TextView x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ListAdapter f473z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f457i = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f468t = 0;
    public int A = -1;
    public final a2.a0 I = new a2.a0(this, 1);

    public h(Context context, j jVar, Window window) {
        this.f451a = context;
        this.f452b = jVar;
        this.c = window;
        f fVar = new f(0);
        fVar.f424b = new WeakReference(jVar);
        this.H = fVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.B = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.C = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.D = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.E = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.F = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        jVar.c().g(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i9, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.H.obtainMessage(i9, onClickListener) : null;
        if (i9 == -3) {
            this.f465q = charSequence;
            this.f466r = messageObtainMessage;
        } else if (i9 == -2) {
            this.f462n = charSequence;
            this.f463o = messageObtainMessage;
        } else {
            if (i9 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f459k = charSequence;
            this.f460l = messageObtainMessage;
        }
    }
}
