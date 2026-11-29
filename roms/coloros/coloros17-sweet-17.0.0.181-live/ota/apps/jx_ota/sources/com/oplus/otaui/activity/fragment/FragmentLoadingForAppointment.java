package com.oplus.otaui.activity.fragment;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.ota.R;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentLoadingForAppointment extends Fragment {
    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_loading_for_appointment, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        l.c("FragmentLoadingForAppointment", "onResume");
    }

    @Override // android.app.Fragment
    public final String toString() {
        return "FragmentLoadingForAppointment{}";
    }
}
