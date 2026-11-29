package com.oplus.otaui.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import ed.a;
import hg.c;
import n8.g;

/* JADX INFO: loaded from: classes2.dex */
public class RouterActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RouterActivity f8228a = null;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        this.f8228a = this;
        if (g.i(this)) {
            g.O1(this.f8228a);
        } else if (c.c(this.f8228a)) {
            g.N1(this.f8228a);
        } else {
            Intent intent = new Intent(this.f8228a, (Class<?>) EntryActivity.class);
            intent.setFlags(32768);
            this.f8228a.startActivity(intent);
        }
        a.I(this.f8228a, "214", "notyfy_button");
        hd.g.j(this.f8228a).b();
        finish();
        overridePendingTransition(0, 0);
    }
}
