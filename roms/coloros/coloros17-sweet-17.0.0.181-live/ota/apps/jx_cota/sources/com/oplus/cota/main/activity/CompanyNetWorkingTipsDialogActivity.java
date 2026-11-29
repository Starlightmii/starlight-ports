package com.oplus.cota.main.activity;

import a8.f;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.a0;
import c8.c;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import r8.a;
import r8.g0;
import r8.h0;

/* JADX INFO: loaded from: classes.dex */
public class CompanyNetWorkingTipsDialogActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f208g.a(this, new f(true));
        a.Q0(true);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        if (cOUIBottomSheetDialogFragment.isAdded()) {
            g0.a("CompanyNetWorkingTipsDialogActivity", "sheetDialogFragment.isAdded ,dismiss first");
            cOUIBottomSheetDialogFragment.dismiss();
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new c());
        cOUIBottomSheetDialogFragment.setDraggable(false);
        cOUIBottomSheetDialogFragment.show(((a0) this.f1446s.f1601b).d, "cota_networking_tips_panel");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        g0.a("CompanyNetWorkingTipsDialogActivity", "onDestroy");
        h0.l(false);
    }
}
