package androidx.activity;

import android.os.Bundle;
import defpackage.g0;
import defpackage.i5;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity {
    public g0 a;

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    class AnonymousClass2 {
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    class AnonymousClass3 {
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        throw null;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        throw null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i5 i5Var;
        g0 g0Var = this.a;
        if (g0Var == null && (i5Var = (i5) getLastNonConfigurationInstance()) != null) {
            g0Var = i5Var.a;
        }
        if (g0Var == null) {
            return null;
        }
        i5 i5Var2 = new i5();
        i5Var2.a = g0Var;
        return i5Var2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        throw null;
    }
}
