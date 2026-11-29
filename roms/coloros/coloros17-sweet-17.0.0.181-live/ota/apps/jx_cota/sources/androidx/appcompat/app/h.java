package androidx.appcompat.app;

import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public int A;
    public int B;
    public int C;
    public boolean E;
    public boolean F;
    public DialogInterface.OnMultiChoiceClickListener H;
    public Cursor I;
    public String J;
    public String K;
    public AdapterView.OnItemSelectedListener L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContextThemeWrapper f309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutInflater f310b;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f316i;
    public DialogInterface.OnClickListener j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public DialogInterface.OnClickListener f319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public DialogInterface.OnClickListener f322p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DialogInterface.OnCancelListener f324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DialogInterface.OnDismissListener f325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public DialogInterface.OnKeyListener f326t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence[] f327u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ListAdapter f328v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public DialogInterface.OnClickListener f329w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f330x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f331y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f332z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f311c = 0;
    public boolean D = false;
    public int G = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f323q = true;

    public h(ContextThemeWrapper contextThemeWrapper) {
        this.f309a = contextThemeWrapper;
        this.f310b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
    }
}
