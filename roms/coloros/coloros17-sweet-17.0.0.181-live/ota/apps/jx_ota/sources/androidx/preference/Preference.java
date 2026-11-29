package androidx.preference;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.t0;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    public boolean A;
    public boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public int K;
    public final int L;
    public u M;
    public ArrayList N;
    public PreferenceGroup O;
    public boolean P;
    public n Q;
    public o R;
    public final a2.a0 S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f1887b;
    public long c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f1888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public aa.g f1889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f1891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f1892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1893j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f1894p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f1895r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Intent f1896s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f1897t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Bundle f1898u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1899v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1900w;
    public final boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f1901y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Object f1902z;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new l();

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i9, int i10) {
        this.f1890g = CborTagType.MAX_VALUE;
        this.f1899v = true;
        this.f1900w = true;
        this.x = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.G = true;
        this.J = true;
        int i11 = R$layout.preference;
        this.K = i11;
        this.S = new a2.a0(this, 2);
        this.f1886a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i9, i10);
        this.f1893j = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_icon, typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_android_icon, 0));
        int i12 = R$styleable.Preference_key;
        int i13 = R$styleable.Preference_android_key;
        String string = typedArrayObtainStyledAttributes.getString(i12);
        this.f1895r = string == null ? typedArrayObtainStyledAttributes.getString(i13) : string;
        int i14 = R$styleable.Preference_title;
        int i15 = R$styleable.Preference_android_title;
        CharSequence text = typedArrayObtainStyledAttributes.getText(i14);
        this.f1891h = text == null ? typedArrayObtainStyledAttributes.getText(i15) : text;
        int i16 = R$styleable.Preference_summary;
        int i17 = R$styleable.Preference_android_summary;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(i16);
        this.f1892i = text2 == null ? typedArrayObtainStyledAttributes.getText(i17) : text2;
        this.f1890g = typedArrayObtainStyledAttributes.getInt(R$styleable.Preference_order, typedArrayObtainStyledAttributes.getInt(R$styleable.Preference_android_order, CborTagType.MAX_VALUE));
        int i18 = R$styleable.Preference_fragment;
        int i19 = R$styleable.Preference_android_fragment;
        String string2 = typedArrayObtainStyledAttributes.getString(i18);
        this.f1897t = string2 == null ? typedArrayObtainStyledAttributes.getString(i19) : string2;
        this.K = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_layout, typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_android_layout, i11));
        this.L = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_widgetLayout, typedArrayObtainStyledAttributes.getResourceId(R$styleable.Preference_android_widgetLayout, 0));
        this.f1899v = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_enabled, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_enabled, true));
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_selectable, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_selectable, true));
        this.f1900w = z10;
        this.x = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_persistent, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_persistent, true));
        int i20 = R$styleable.Preference_dependency;
        int i21 = R$styleable.Preference_android_dependency;
        String string3 = typedArrayObtainStyledAttributes.getString(i20);
        this.f1901y = string3 == null ? typedArrayObtainStyledAttributes.getString(i21) : string3;
        int i22 = R$styleable.Preference_allowDividerAbove;
        this.D = typedArrayObtainStyledAttributes.getBoolean(i22, typedArrayObtainStyledAttributes.getBoolean(i22, z10));
        int i23 = R$styleable.Preference_allowDividerBelow;
        this.E = typedArrayObtainStyledAttributes.getBoolean(i23, typedArrayObtainStyledAttributes.getBoolean(i23, z10));
        int i24 = R$styleable.Preference_defaultValue;
        if (typedArrayObtainStyledAttributes.hasValue(i24)) {
            this.f1902z = u(typedArrayObtainStyledAttributes, i24);
        } else {
            int i25 = R$styleable.Preference_android_defaultValue;
            if (typedArrayObtainStyledAttributes.hasValue(i25)) {
                this.f1902z = u(typedArrayObtainStyledAttributes, i25);
            }
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_shouldDisableView, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_shouldDisableView, true));
        int i26 = R$styleable.Preference_singleLineTitle;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i26);
        this.F = zHasValue;
        if (zHasValue) {
            this.G = typedArrayObtainStyledAttributes.getBoolean(i26, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_singleLineTitle, true));
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_iconSpaceReserved, typedArrayObtainStyledAttributes.getBoolean(R$styleable.Preference_android_iconSpaceReserved, false));
        int i27 = R$styleable.Preference_isPreferenceVisible;
        this.C = typedArrayObtainStyledAttributes.getBoolean(i27, typedArrayObtainStyledAttributes.getBoolean(i27, true));
        int i28 = R$styleable.Preference_enableCopying;
        this.I = typedArrayObtainStyledAttributes.getBoolean(i28, typedArrayObtainStyledAttributes.getBoolean(i28, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void C(View view, boolean z10) {
        view.setEnabled(z10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                C(viewGroup.getChildAt(childCount), z10);
            }
        }
    }

    public final void A(int i9) {
        if (E() && i9 != j(~i9)) {
            SharedPreferences.Editor editorA = this.f1887b.a();
            editorA.putInt(this.f1895r, i9);
            if (this.f1887b.f1971e) {
                return;
            }
            editorA.apply();
        }
    }

    public final void B(String str) {
        if (E() && !TextUtils.equals(str, k(null))) {
            SharedPreferences.Editor editorA = this.f1887b.a();
            editorA.putString(this.f1895r, str);
            if (this.f1887b.f1971e) {
                return;
            }
            editorA.apply();
        }
    }

    public boolean D() {
        return !m();
    }

    public final boolean E() {
        return (this.f1887b == null || !this.x || TextUtils.isEmpty(this.f1895r)) ? false : true;
    }

    public final void F() {
        ArrayList arrayList;
        PreferenceScreen preferenceScreen;
        String str = this.f1901y;
        if (str != null) {
            z zVar = this.f1887b;
            Preference preferenceG = null;
            if (zVar != null && (preferenceScreen = zVar.f1973g) != null) {
                preferenceG = preferenceScreen.G(str);
            }
            if (preferenceG == null || (arrayList = preferenceG.N) == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i9 = this.f1890g;
        int i10 = preference2.f1890g;
        if (i9 != i10) {
            return i9 - i10;
        }
        CharSequence charSequence = this.f1891h;
        CharSequence charSequence2 = preference2.f1891h;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.f1891h.toString());
    }

    public final boolean f(Serializable serializable) {
        m mVar = this.f1888e;
        return mVar == null || mVar.d(this, serializable);
    }

    public void g(Bundle bundle) {
        Parcelable parcelable;
        if (TextUtils.isEmpty(this.f1895r) || (parcelable = bundle.getParcelable(this.f1895r)) == null) {
            return;
        }
        this.P = false;
        v(parcelable);
        if (!this.P) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void h(Bundle bundle) {
        if (TextUtils.isEmpty(this.f1895r)) {
            return;
        }
        this.P = false;
        Parcelable parcelableW = w();
        if (!this.P) {
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
        if (parcelableW != null) {
            bundle.putParcelable(this.f1895r, parcelableW);
        }
    }

    public long i() {
        return this.c;
    }

    public final int j(int i9) {
        return !E() ? i9 : this.f1887b.b().getInt(this.f1895r, i9);
    }

    public final String k(String str) {
        return !E() ? str : this.f1887b.b().getString(this.f1895r, str);
    }

    public CharSequence l() {
        o oVar = this.R;
        return oVar != null ? oVar.e(this) : this.f1892i;
    }

    public boolean m() {
        return this.f1899v && this.A && this.B;
    }

    public void n() {
        int iIndexOf;
        u uVar = this.M;
        if (uVar == null || (iIndexOf = uVar.c.indexOf(this)) == -1) {
            return;
        }
        uVar.notifyItemChanged(iIndexOf, this);
    }

    public void o(boolean z10) {
        ArrayList arrayList = this.N;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Preference preference = (Preference) arrayList.get(i9);
            if (preference.A == z10) {
                preference.A = !z10;
                preference.o(preference.D());
                preference.n();
            }
        }
    }

    public void p() {
        PreferenceScreen preferenceScreen;
        String str = this.f1901y;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        z zVar = this.f1887b;
        Preference preferenceG = null;
        if (zVar != null && (preferenceScreen = zVar.f1973g) != null) {
            preferenceG = preferenceScreen.G(str);
        }
        if (preferenceG == null) {
            StringBuilder sbV = androidx.view.e.v("Dependency \"", str, "\" not found for preference \"");
            sbV.append(this.f1895r);
            sbV.append("\" (title: \"");
            sbV.append((Object) this.f1891h);
            sbV.append("\"");
            throw new IllegalStateException(sbV.toString());
        }
        if (preferenceG.N == null) {
            preferenceG.N = new ArrayList();
        }
        preferenceG.N.add(this);
        boolean zD = preferenceG.D();
        if (this.A == zD) {
            this.A = !zD;
            o(D());
            n();
        }
    }

    public final void q(z zVar) {
        long j2;
        this.f1887b = zVar;
        if (!this.d) {
            synchronized (zVar) {
                j2 = zVar.f1970b;
                zVar.f1970b = 1 + j2;
            }
            this.c = j2;
        }
        if (E()) {
            z zVar2 = this.f1887b;
            if ((zVar2 != null ? zVar2.b() : null).contains(this.f1895r)) {
                y(null, true);
                return;
            }
        }
        Object obj = this.f1902z;
        if (obj != null) {
            y(obj, false);
        }
    }

    public void r(c0 c0Var) {
        Integer numValueOf;
        View view = c0Var.itemView;
        view.setOnClickListener(this.S);
        view.setId(0);
        TextView textView = (TextView) c0Var.c(R.id.summary);
        if (textView != null) {
            CharSequence charSequenceL = l();
            if (TextUtils.isEmpty(charSequenceL)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceL);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) c0Var.c(R.id.title);
        boolean z10 = this.f1900w;
        if (textView2 != null) {
            CharSequence charSequence = this.f1891h;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.F) {
                    textView2.setSingleLine(this.G);
                }
                if (!z10 && m() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) c0Var.c(R.id.icon);
        boolean z11 = this.H;
        if (imageView != null) {
            int i9 = this.f1893j;
            if (i9 != 0 || this.f1894p != null) {
                if (this.f1894p == null) {
                    this.f1894p = hg.c.s(this.f1886a, i9);
                }
                Drawable drawable = this.f1894p;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f1894p != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(z11 ? 4 : 8);
            }
        }
        View viewC = c0Var.c(R$id.icon_frame);
        if (viewC == null) {
            viewC = c0Var.c(R.id.icon_frame);
        }
        if (viewC != null) {
            if (this.f1894p != null) {
                viewC.setVisibility(0);
            } else {
                viewC.setVisibility(z11 ? 4 : 8);
            }
        }
        if (this.J) {
            C(view, m());
        } else {
            C(view, true);
        }
        view.setFocusable(z10);
        view.setClickable(z10);
        c0Var.f1933b = this.D;
        c0Var.c = this.E;
        boolean z12 = this.I;
        if (z12 && this.Q == null) {
            this.Q = new n(this);
        }
        view.setOnCreateContextMenuListener(z12 ? this.Q : null);
        view.setLongClickable(z12);
        if (!z12 || z10) {
            return;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        androidx.core.view.e0.q(view, null);
    }

    public void s() {
    }

    public void t() {
        F();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequence = this.f1891h;
        if (!TextUtils.isEmpty(charSequence)) {
            sb2.append(charSequence);
            sb2.append(' ');
        }
        CharSequence charSequenceL = l();
        if (!TextUtils.isEmpty(charSequenceL)) {
            sb2.append(charSequenceL);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public Object u(TypedArray typedArray, int i9) {
        return null;
    }

    public void v(Parcelable parcelable) {
        this.P = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Parcelable w() {
        this.P = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void x(Object obj) {
    }

    public void y(Object obj, boolean z10) {
        x(obj);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.preference.y, java.lang.Object] */
    public void z(View view) {
        Intent intent;
        ?? r1;
        if (m() && this.f1900w) {
            s();
            aa.g gVar = this.f1889f;
            if (gVar != null) {
                gVar.n(this);
                return;
            }
            z zVar = this.f1887b;
            if ((zVar == null || (r1 = zVar.f1974h) == 0 || !r1.e(this)) && (intent = this.f1896s) != null) {
                this.f1886a.startActivity(intent);
            }
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t.a.b(context, R$attr.preferenceStyle, R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
