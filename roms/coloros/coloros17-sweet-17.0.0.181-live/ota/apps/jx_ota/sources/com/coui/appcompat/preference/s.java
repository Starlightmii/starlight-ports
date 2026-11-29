package com.coui.appcompat.preference;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.DialogPreference;
import androidx.preference.ListPreference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.support.preference.R$layout;

/* JADX INFO: loaded from: classes.dex */
public class s extends androidx.preference.r {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public t f4328g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f4329h0 = true;

    @Override // androidx.preference.r, androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewB = super.B(layoutInflater, viewGroup, bundle);
        androidx.preference.q qVar = this.Y;
        qVar.c = 0;
        qVar.f1952b = null;
        ((androidx.preference.r) qVar.f1953e).f1954a0.invalidateItemDecorations();
        qVar.c = 0;
        ((androidx.preference.r) qVar.f1953e).f1954a0.invalidateItemDecorations();
        return viewB;
    }

    @Override // androidx.preference.r, androidx.fragment.app.u
    public void D() {
        t tVar = this.f4328g0;
        if (tVar != null) {
            tVar.f4337j = null;
        }
        super.D();
    }

    @Override // androidx.preference.r, androidx.fragment.app.u
    public void M(View view, Bundle bundle) {
        t tVar;
        super.M(view, bundle);
        RecyclerView recyclerView = this.f1954a0;
        if (recyclerView == null || (tVar = this.f4328g0) == null || !this.f4329h0) {
            return;
        }
        recyclerView.removeItemDecoration(tVar);
        if (this.f4328g0.f4337j == null) {
            this.f4328g0 = new t(k(), this.Z.f1973g);
        }
        this.f1954a0.addItemDecoration(this.f4328g0);
    }

    @Override // androidx.preference.r
    public void a0() {
    }

    @Override // androidx.preference.r
    public final RecyclerView b0(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) layoutInflater.inflate(R$layout.coui_preference_recyclerview, viewGroup, false);
        cOUIRecyclerView.setEnablePointerDownAction(false);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(1));
        cOUIRecyclerView.setForceDarkAllowed(false);
        return cOUIRecyclerView;
    }

    @Override // androidx.preference.r, androidx.preference.w
    public final void f(DialogPreference dialogPreference) {
        androidx.fragment.app.q lVar;
        if (this.x.z("androidx.preference.PreferenceFragment.DIALOG") != null) {
            return;
        }
        if (dialogPreference instanceof COUIActivityDialogPreference) {
            String str = dialogPreference.f1895r;
            lVar = new d();
            Bundle bundle = new Bundle(1);
            bundle.putString("key", str);
            lVar.Y(bundle);
        } else if (dialogPreference instanceof COUIEditTextPreference) {
            String str2 = dialogPreference.f1895r;
            lVar = new i();
            Bundle bundle2 = new Bundle(1);
            bundle2.putString("key", str2);
            lVar.Y(bundle2);
        } else if (dialogPreference instanceof COUIMultiSelectListPreference) {
            String str3 = dialogPreference.f1895r;
            lVar = new r();
            Bundle bundle3 = new Bundle(1);
            bundle3.putString("key", str3);
            lVar.Y(bundle3);
        } else {
            if (!(dialogPreference instanceof ListPreference)) {
                super.f(dialogPreference);
                return;
            }
            String str4 = dialogPreference.f1895r;
            lVar = new l();
            Bundle bundle4 = new Bundle(1);
            bundle4.putString("key", str4);
            lVar.Y(bundle4);
        }
        lVar.Z(this);
        lVar.c0(this.x, "androidx.preference.PreferenceFragment.DIALOG");
    }
}
