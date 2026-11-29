package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PreferenceScreen f1961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1962b;
    public ArrayList c;
    public final ArrayList d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.k f1964f = new a2.k(this, 11);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f1963e = new Handler();

    public u(PreferenceScreen preferenceScreen) {
        this.f1961a = preferenceScreen;
        preferenceScreen.M = this;
        this.f1962b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        setHasStableIds(preferenceScreen.f1916b0);
        e();
    }

    public static boolean d(PreferenceGroup preferenceGroup) {
        return preferenceGroup.Z != Integer.MAX_VALUE;
    }

    public final ArrayList a(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Preference> arrayList2 = new ArrayList();
        int size = preferenceGroup.V.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Preference preferenceH = preferenceGroup.H(i10);
            if (preferenceH.C) {
                if (!d(preferenceGroup) || i9 < preferenceGroup.Z) {
                    arrayList.add(preferenceH);
                } else {
                    arrayList2.add(preferenceH);
                }
                if (preferenceH instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceH;
                    if (preferenceGroup2 instanceof PreferenceScreen) {
                        continue;
                    } else {
                        if (d(preferenceGroup) && d(preferenceGroup2)) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : a(preferenceGroup2)) {
                            if (!d(preferenceGroup) || i9 < preferenceGroup.Z) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i9++;
                        }
                    }
                } else {
                    i9++;
                }
            }
        }
        if (d(preferenceGroup) && i9 > preferenceGroup.Z) {
            long j2 = preferenceGroup.c;
            e eVar = new e(preferenceGroup.f1886a);
            eVar.K = R$layout.expand_button;
            int i11 = R$drawable.ic_arrow_down_24dp;
            Context context = eVar.f1886a;
            Drawable drawableS = hg.c.s(context, i11);
            if (eVar.f1894p != drawableS) {
                eVar.f1894p = drawableS;
                eVar.f1893j = 0;
                eVar.n();
            }
            eVar.f1893j = i11;
            String string = context.getString(R$string.expand_button_title);
            if ((string == null && eVar.f1891h != null) || (string != null && !string.equals(eVar.f1891h))) {
                eVar.f1891h = string;
                eVar.n();
            }
            if (999 != eVar.f1890g) {
                eVar.f1890g = 999;
                u uVar = eVar.M;
                if (uVar != null) {
                    Handler handler = uVar.f1963e;
                    a2.k kVar = uVar.f1964f;
                    handler.removeCallbacks(kVar);
                    handler.post(kVar);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            CharSequence string2 = null;
            for (Preference preference2 : arrayList2) {
                CharSequence charSequence = preference2.f1891h;
                boolean z10 = preference2 instanceof PreferenceGroup;
                if (z10 && !TextUtils.isEmpty(charSequence)) {
                    arrayList3.add((PreferenceGroup) preference2);
                }
                if (arrayList3.contains(preference2.O)) {
                    if (z10) {
                        arrayList3.add((PreferenceGroup) preference2);
                    }
                } else if (!TextUtils.isEmpty(charSequence)) {
                    string2 = string2 == null ? charSequence : eVar.f1886a.getString(R$string.summary_collapsed_preference_list, string2, charSequence);
                }
            }
            if (eVar.R != null) {
                throw new IllegalStateException("Preference already has a SummaryProvider set.");
            }
            if (!TextUtils.equals(eVar.f1892i, string2)) {
                eVar.f1892i = string2;
                eVar.n();
            }
            eVar.T = j2 + 1000000;
            eVar.f1889f = new aa.g(2, this, preferenceGroup);
            arrayList.add(eVar);
        }
        return arrayList;
    }

    public final void b(ArrayList arrayList, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.V);
        }
        int size = preferenceGroup.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            Preference preferenceH = preferenceGroup.H(i9);
            arrayList.add(preferenceH);
            t tVar = new t(preferenceH);
            if (!this.d.contains(tVar)) {
                this.d.add(tVar);
            }
            if (preferenceH instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceH;
                if (!(preferenceGroup2 instanceof PreferenceScreen)) {
                    b(arrayList, preferenceGroup2);
                }
            }
            preferenceH.M = this;
        }
    }

    public final Preference c(int i9) {
        if (i9 < 0 || i9 >= this.c.size()) {
            return null;
        }
        return (Preference) this.c.get(i9);
    }

    public final void e() {
        Iterator it = this.f1962b.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).M = null;
        }
        ArrayList arrayList = new ArrayList(this.f1962b.size());
        this.f1962b = arrayList;
        PreferenceScreen preferenceScreen = this.f1961a;
        b(arrayList, preferenceScreen);
        this.c = a(preferenceScreen);
        notifyDataSetChanged();
        Iterator it2 = this.f1962b.iterator();
        while (it2.hasNext()) {
            ((Preference) it2.next()).getClass();
        }
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.t0
    public final long getItemId(int i9) {
        if (hasStableIds()) {
            return c(i9).i();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemViewType(int i9) {
        t tVar = new t(c(i9));
        ArrayList arrayList = this.d;
        int iIndexOf = arrayList.indexOf(tVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = arrayList.size();
        arrayList.add(tVar);
        return size;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        c(i9).r((c0) w1Var);
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        t tVar = (t) this.d.get(i9);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, R$styleable.BackgroundStyle);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.BackgroundStyle_android_selectableItemBackground);
        if (drawable == null) {
            drawable = hg.c.s(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(tVar.f1959a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.q(viewInflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i10 = tVar.f1960b;
            if (i10 != 0) {
                layoutInflaterFrom.inflate(i10, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new c0(viewInflate);
    }
}
