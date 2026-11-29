package androidx.preference;

import android.R;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.k0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends androidx.fragment.app.u implements y, w, x, a {
    public z Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RecyclerView f1954a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1955b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f1956c0;
    public final q Y = new q(this, 1);
    public int d0 = R$layout.preference_list_fragment;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final aa.e f1957e0 = new aa.e(this, 2);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final a2.k f1958f0 = new a2.k(this, 9);

    @Override // androidx.fragment.app.u
    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray typedArrayObtainStyledAttributes = k().obtainStyledAttributes(null, R$styleable.PreferenceFragmentCompat, R$attr.preferenceFragmentCompatStyle, 0);
        this.d0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PreferenceFragmentCompat_android_layout, this.d0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.PreferenceFragmentCompat_android_divider);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.PreferenceFragmentCompat_android_dividerHeight, -1);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PreferenceFragmentCompat_allowDividerAfterLastItem, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(k());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.d0, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        RecyclerView recyclerViewB0 = b0(layoutInflaterCloneInContext, viewGroup2);
        this.f1954a0 = recyclerViewB0;
        q qVar = this.Y;
        recyclerViewB0.addItemDecoration(qVar);
        if (drawable != null) {
            qVar.getClass();
            qVar.c = drawable.getIntrinsicHeight();
        } else {
            qVar.c = 0;
        }
        qVar.f1952b = drawable;
        ((r) qVar.f1953e).f1954a0.invalidateItemDecorations();
        if (dimensionPixelSize != -1) {
            qVar.c = dimensionPixelSize;
            ((r) qVar.f1953e).f1954a0.invalidateItemDecorations();
        }
        qVar.d = z10;
        if (this.f1954a0.getParent() == null) {
            viewGroup2.addView(this.f1954a0);
        }
        this.f1957e0.post(this.f1958f0);
        return viewInflate;
    }

    @Override // androidx.fragment.app.u
    public void D() {
        aa.e eVar = this.f1957e0;
        eVar.removeCallbacks(this.f1958f0);
        eVar.removeMessages(1);
        if (this.f1955b0) {
            this.f1954a0.setAdapter(null);
            PreferenceScreen preferenceScreen = this.Z.f1973g;
            if (preferenceScreen != null) {
                preferenceScreen.t();
            }
        }
        this.f1954a0 = null;
        this.J = true;
    }

    @Override // androidx.fragment.app.u
    public final void J(Bundle bundle) {
        PreferenceScreen preferenceScreen = this.Z.f1973g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.h(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.u
    public final void K() {
        this.J = true;
        z zVar = this.Z;
        zVar.f1974h = this;
        zVar.f1975i = this;
    }

    @Override // androidx.fragment.app.u
    public final void L() {
        this.J = true;
        z zVar = this.Z;
        zVar.f1974h = null;
        zVar.f1975i = null;
    }

    @Override // androidx.fragment.app.u
    public void M(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.Z.f1973g) != null) {
            preferenceScreen2.g(bundle2);
        }
        if (this.f1955b0 && (preferenceScreen = this.Z.f1973g) != null) {
            this.f1954a0.setAdapter(new u(preferenceScreen));
            preferenceScreen.p();
        }
        this.f1956c0 = true;
    }

    @Override // androidx.preference.x
    public final void a() {
    }

    public abstract void a0();

    public RecyclerView b0(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        RecyclerView recyclerView;
        if (k().getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(R$id.recycler_view)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(R$layout.preference_recyclerview, viewGroup, false);
        recyclerView2.setLayoutManager(new LinearLayoutManager(1));
        recyclerView2.setAccessibilityDelegateCompat(new b0(recyclerView2));
        return recyclerView2;
    }

    @Override // androidx.preference.a
    public final Preference c(String str) {
        PreferenceScreen preferenceScreen;
        z zVar = this.Z;
        if (zVar == null || (preferenceScreen = zVar.f1973g) == null) {
            return null;
        }
        return preferenceScreen.G(str);
    }

    @Override // androidx.preference.y
    public final boolean e(Preference preference) {
        if (preference.f1897t == null) {
            return false;
        }
        Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
        k0 k0VarH0 = T().h0();
        if (preference.f1898u == null) {
            preference.f1898u = new Bundle();
        }
        Bundle bundle = preference.f1898u;
        androidx.fragment.app.f0 f0VarC = k0VarH0.C();
        T().getClassLoader();
        androidx.fragment.app.u uVarA = f0VarC.a(preference.f1897t);
        uVarA.Y(bundle);
        uVarA.Z(this);
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(k0VarH0);
        aVar.g(((View) this.L.getParent()).getId(), uVarA);
        if (!aVar.f1639h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        aVar.f1638g = true;
        aVar.f1640i = null;
        aVar.d(false);
        return true;
    }

    @Override // androidx.preference.w
    public void f(DialogPreference dialogPreference) {
        androidx.fragment.app.q kVar;
        if (this.x.z("androidx.preference.PreferenceFragment.DIALOG") != null) {
            return;
        }
        if (dialogPreference instanceof EditTextPreference) {
            String str = dialogPreference.f1895r;
            kVar = new d();
            Bundle bundle = new Bundle(1);
            bundle.putString("key", str);
            kVar.Y(bundle);
        } else if (dialogPreference instanceof ListPreference) {
            String str2 = dialogPreference.f1895r;
            kVar = new h();
            Bundle bundle2 = new Bundle(1);
            bundle2.putString("key", str2);
            kVar.Y(bundle2);
        } else {
            if (!(dialogPreference instanceof MultiSelectListPreference)) {
                throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + dialogPreference.getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
            }
            String str3 = dialogPreference.f1895r;
            kVar = new k();
            Bundle bundle3 = new Bundle(1);
            bundle3.putString("key", str3);
            kVar.Y(bundle3);
        }
        kVar.Z(this);
        kVar.c0(this.x, "androidx.preference.PreferenceFragment.DIALOG");
    }

    @Override // androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        TypedValue typedValue = new TypedValue();
        i().getTheme().resolveAttribute(R$attr.preferenceTheme, typedValue, true);
        int i9 = typedValue.resourceId;
        if (i9 == 0) {
            i9 = R$style.PreferenceThemeOverlay;
        }
        i().getTheme().applyStyle(i9, false);
        z zVar = new z(k());
        this.Z = zVar;
        zVar.f1976j = this;
        Bundle bundle2 = this.f1758f;
        if (bundle2 != null) {
            bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        }
        a0();
    }
}
