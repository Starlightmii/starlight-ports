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
public final class k {
    public NestedScrollView A;
    public Drawable C;
    public ImageView D;
    public TextView E;
    public TextView F;
    public View G;
    public ListAdapter H;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final boolean O;
    public final i P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f352c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AlertController$RecycleListView f355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f357i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f360m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f364q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f366s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f367t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Button f370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Message f372y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f373z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f361n = false;
    public int B = 0;
    public int I = -1;
    public final a8.b0 Q = new a8.b0(2, this);

    public k(Context context, m mVar, Window window) {
        this.f350a = context;
        this.f351b = mVar;
        this.f352c = window;
        i iVar = new i();
        iVar.f335b = new WeakReference(mVar);
        this.P = iVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        mVar.supportRequestWindowFeature(1);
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

    public final void c(int i7, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Drawable drawable) {
        Message messageObtainMessage = onClickListener != null ? this.P.obtainMessage(i7, onClickListener) : null;
        if (i7 == -3) {
            this.f371x = charSequence;
            this.f372y = messageObtainMessage;
            this.f373z = drawable;
        } else if (i7 == -2) {
            this.f367t = charSequence;
            this.f368u = messageObtainMessage;
            this.f369v = drawable;
        } else {
            if (i7 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f363p = charSequence;
            this.f364q = messageObtainMessage;
            this.f365r = drawable;
        }
    }
}
