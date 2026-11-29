package androidx.preference;

import android.R;
import android.app.DialogFragment;
import android.app.Fragment;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class PreferenceFragment extends Fragment implements y, w, x, a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f1910b;
    public RecyclerView c;
    public ContextThemeWrapper d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1909a = new q(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1911e = R$layout.preference_list_fragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aa.e f1912f = new aa.e(this, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a2.k f1913g = new a2.k(this, 8);

    @Override // androidx.preference.x
    public final void a() {
        getActivity();
    }

    public abstract void b();

    @Override // androidx.preference.a
    public final Preference c(String str) {
        PreferenceScreen preferenceScreen;
        z zVar = this.f1910b;
        if (zVar == null || (preferenceScreen = zVar.f1973g) == null) {
            return null;
        }
        return preferenceScreen.G(str);
    }

    @Override // androidx.preference.y
    public final boolean e(Preference preference) {
        if (preference.f1897t != null) {
            getActivity();
        }
        return false;
    }

    @Override // androidx.preference.w
    public final void f(DialogPreference dialogPreference) {
        DialogFragment multiSelectListPreferenceDialogFragment;
        getActivity();
        if (getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") != null) {
            return;
        }
        if (dialogPreference instanceof EditTextPreference) {
            String str = dialogPreference.f1895r;
            multiSelectListPreferenceDialogFragment = new EditTextPreferenceDialogFragment();
            Bundle bundle = new Bundle(1);
            bundle.putString("key", str);
            multiSelectListPreferenceDialogFragment.setArguments(bundle);
        } else if (dialogPreference instanceof ListPreference) {
            String str2 = dialogPreference.f1895r;
            multiSelectListPreferenceDialogFragment = new ListPreferenceDialogFragment();
            Bundle bundle2 = new Bundle(1);
            bundle2.putString("key", str2);
            multiSelectListPreferenceDialogFragment.setArguments(bundle2);
        } else {
            if (!(dialogPreference instanceof MultiSelectListPreference)) {
                throw new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
            }
            String str3 = dialogPreference.f1895r;
            multiSelectListPreferenceDialogFragment = new MultiSelectListPreferenceDialogFragment();
            Bundle bundle3 = new Bundle(1);
            bundle3.putString("key", str3);
            multiSelectListPreferenceDialogFragment.setArguments(bundle3);
        }
        multiSelectListPreferenceDialogFragment.setTargetFragment(this, 0);
        multiSelectListPreferenceDialogFragment.show(getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(R$attr.preferenceTheme, typedValue, true);
        int i9 = typedValue.resourceId;
        if (i9 == 0) {
            i9 = R$style.PreferenceThemeOverlay;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getActivity(), i9);
        this.d = contextThemeWrapper;
        z zVar = new z(contextThemeWrapper);
        this.f1910b = zVar;
        zVar.f1976j = this;
        if (getArguments() != null) {
            getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        }
        b();
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        ContextThemeWrapper contextThemeWrapper = this.d;
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, R$styleable.PreferenceFragment, t.a.b(contextThemeWrapper, R$attr.preferenceFragmentStyle, R.attr.preferenceFragmentStyle), 0);
        this.f1911e = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PreferenceFragment_android_layout, this.f1911e);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.PreferenceFragment_android_divider);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.PreferenceFragment_android_dividerHeight, -1);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PreferenceFragment_allowDividerAfterLastItem, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.d);
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f1911e, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new RuntimeException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!this.d.getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R$id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R$layout.preference_recyclerview, viewGroup2, false);
            getActivity();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setAccessibilityDelegateCompat(new b0(recyclerView));
        }
        this.c = recyclerView;
        q qVar = this.f1909a;
        recyclerView.addItemDecoration(qVar);
        if (drawable != null) {
            qVar.getClass();
            qVar.c = drawable.getIntrinsicHeight();
        } else {
            qVar.c = 0;
        }
        qVar.f1952b = drawable;
        PreferenceFragment preferenceFragment = (PreferenceFragment) qVar.f1953e;
        preferenceFragment.c.invalidateItemDecorations();
        if (dimensionPixelSize != -1) {
            qVar.c = dimensionPixelSize;
            preferenceFragment.c.invalidateItemDecorations();
        }
        qVar.d = z10;
        if (this.c.getParent() == null) {
            viewGroup2.addView(this.c);
        }
        this.f1912f.post(this.f1913g);
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        a2.k kVar = this.f1913g;
        aa.e eVar = this.f1912f;
        eVar.removeCallbacks(kVar);
        eVar.removeMessages(1);
        this.c = null;
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = this.f1910b.f1973g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.h(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        z zVar = this.f1910b;
        zVar.f1974h = this;
        zVar.f1975i = this;
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        z zVar = this.f1910b;
        zVar.f1974h = null;
        zVar.f1975i = null;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreen;
        super.onViewCreated(view, bundle);
        if (bundle == null || (bundle2 = bundle.getBundle("android:preferences")) == null || (preferenceScreen = this.f1910b.f1973g) == null) {
            return;
        }
        preferenceScreen.g(bundle2);
    }
}
