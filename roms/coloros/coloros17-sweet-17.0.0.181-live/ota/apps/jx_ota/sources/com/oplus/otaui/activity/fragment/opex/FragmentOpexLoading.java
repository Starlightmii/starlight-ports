package com.oplus.otaui.activity.fragment.opex;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.ota.R;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentOpexLoading extends Fragment {
    public FragmentOpexLoading() {
        l.c("FragmentOpexLoading", "FragmentOpexLoading add");
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_opex_loading, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        l.c("FragmentOpexLoading", "onResume");
    }

    @Override // android.app.Fragment
    public final String toString() {
        return "FragmentOpexLoading{}";
    }
}
