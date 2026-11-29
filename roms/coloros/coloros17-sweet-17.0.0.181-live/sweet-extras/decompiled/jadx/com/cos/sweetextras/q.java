package com.cos.sweetextras;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class q implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText a;
    public final /* synthetic */ SharedPreferences b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ SweetExtrasActivity e;

    public q(SweetExtrasActivity sweetExtrasActivity, EditText editText, SharedPreferences sharedPreferences, String str, boolean z) {
        this.e = sweetExtrasActivity;
        this.a = editText;
        this.b = sharedPreferences;
        this.c = str;
        this.d = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String strTrim = this.a.getText().toString().trim();
        boolean zStartsWith = strTrim.startsWith("https://");
        SweetExtrasActivity sweetExtrasActivity = this.e;
        if (!zStartsWith) {
            sweetExtrasActivity.toast("Only HTTPS URLs are allowed");
            return;
        }
        this.b.edit().putString(this.c, strTrim).apply();
        sweetExtrasActivity.toast("Fetching…");
        new Thread(new p(this, strTrim, 1)).start();
    }
}
