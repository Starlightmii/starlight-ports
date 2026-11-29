package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.oplus.romupdate.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class r1 {
    public final n1 a;
    public final int b;

    public r1(Context context) {
        int iB = s1.b(context, 0);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, s1.b(context, iB));
        n1 n1Var = new n1();
        n1Var.j = -1;
        n1Var.a = contextThemeWrapper;
        n1Var.b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        VarHandle.storeStoreFence();
        this.a = n1Var;
        this.b = iB;
    }

    public final s1 a() {
        int i;
        n1 n1Var = this.a;
        ContextThemeWrapper contextThemeWrapper = n1Var.a;
        int iB = s1.b(contextThemeWrapper, this.b);
        int i2 = 1;
        if (iB == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i = typedValue.resourceId;
        } else {
            i = iB;
        }
        s1 s1Var = new s1(contextThemeWrapper, i);
        i2 i2Var = new i2();
        i2Var.a = s1Var;
        VarHandle.storeStoreFence();
        s1Var.b = i2Var;
        x1 x1VarA = s1Var.a();
        if (iB == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iB = typedValue2.resourceId;
        }
        ((h2) x1VarA).M = iB;
        x1VarA.d();
        Context context = s1Var.getContext();
        Window window = s1Var.getWindow();
        q1 q1Var = new q1();
        q1Var.p = -1;
        r0 r0Var = new r0(i2);
        r0Var.b = q1Var;
        VarHandle.storeStoreFence();
        q1Var.t = r0Var;
        q1Var.a = context;
        q1Var.b = s1Var;
        q1Var.c = window;
        o1 o1Var = new o1(0);
        o1Var.b = new WeakReference(s1Var);
        q1Var.s = o1Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, ac.f, R.attr.alertDialogStyle, 0);
        q1Var.q = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        q1Var.r = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        s1Var.a().f(1);
        VarHandle.storeStoreFence();
        s1Var.c = q1Var;
        VarHandle.storeStoreFence();
        View view = n1Var.e;
        if (view != null) {
            q1Var.n = view;
        } else {
            CharSequence charSequence = n1Var.d;
            if (charSequence != null) {
                q1Var.d = charSequence;
                TextView textView = q1Var.l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = n1Var.c;
            if (drawable != null) {
                q1Var.j = drawable;
                ImageView imageView = q1Var.k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    q1Var.k.setImageDrawable(drawable);
                }
            }
        }
        if (n1Var.g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) n1Var.b.inflate(resourceId, (ViewGroup) null);
            if (!n1Var.i) {
                resourceId2 = resourceId3;
            }
            ListAdapter p1Var = n1Var.g;
            if (p1Var == null) {
                p1Var = new p1(n1Var.a, resourceId2, android.R.id.text1, null);
            }
            q1Var.o = p1Var;
            q1Var.p = n1Var.j;
            if (n1Var.h != null) {
                m1 m1Var = new m1();
                m1Var.b = n1Var;
                m1Var.a = q1Var;
                VarHandle.storeStoreFence();
                alertController$RecycleListView.setOnItemClickListener(m1Var);
            }
            if (n1Var.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            q1Var.e = alertController$RecycleListView;
        }
        s1Var.setCancelable(true);
        s1Var.setCanceledOnTouchOutside(true);
        s1Var.setOnCancelListener(null);
        s1Var.setOnDismissListener(null);
        ca caVar = n1Var.f;
        if (caVar != null) {
            s1Var.setOnKeyListener(caVar);
        }
        return s1Var;
    }
}
