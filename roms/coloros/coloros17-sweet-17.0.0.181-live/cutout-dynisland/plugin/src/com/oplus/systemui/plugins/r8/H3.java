package com.oplus.systemui.plugins.r8;

import com.oplus.vfxsdk.naive.parse.COEView;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H3 implements Runnable {
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ COEView c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ H3(COEView cOEView, String str, boolean z) {
        this.c = cOEView;
        this.d = str;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IOException {
        switch (this.b) {
            case 0:
                COEView.loadFromStorageAsync$lambda$11$lambda$10(this.d, this.c, this.e);
                break;
            default:
                COEView.loadAsync$lambda$13$lambda$12(this.c, this.d, this.e);
                break;
        }
    }

    public /* synthetic */ H3(String str, COEView cOEView, boolean z) {
        this.d = str;
        this.c = cOEView;
        this.e = z;
    }
}
