package com.oplus.cota.main.activity;

import a8.d0;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.cota.R;
import h9.a;
import java.util.Timer;
import r8.g0;
import s5.b;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public final class InterceptActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Intent f5262z;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.b(getContentResolver(), "cota_has_update", 0);
        Intent intent = getIntent();
        if (intent != null) {
            this.f5262z = new Intent(intent);
        }
        System.currentTimeMillis();
        String str = b.f8968b;
        s5.a.f8967a.a(this);
        setTheme(R.style.DarkForceStyle);
        setContentView(R.layout.activity_intercept);
        r8.a.l0(getWindow());
        if (intent.getBooleanExtra("force_show", false)) {
            g0.a("InterceptActivity", "setting timer=60000");
            new Timer().schedule(new d0(0, this), 60000L);
        } else {
            e eVarK = e.k();
            synchronized (eVarK.f11097i) {
            }
        }
    }
}
