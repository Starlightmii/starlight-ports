package com.oplus.systemui.livealert.seedling.origin;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.oplus.systemui.plugins.r8.Tm;
import com.oplus.systemui.plugins.r8.Ze;

/* JADX INFO: loaded from: classes.dex */
public final class p extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, Handler handler, int i) {
        super(handler);
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                rVar.d();
                rVar.c();
                break;
            case 1:
                Tm tm = (Tm) this.b;
                if (tm.c && (cursor = tm.d) != null && !cursor.isClosed()) {
                    tm.b = tm.d.requery();
                    break;
                }
                break;
            case 2:
                super.onChange(z);
                com.pantanal.server.content.upkmanage.config.a aVar = (com.pantanal.server.content.upkmanage.config.a) this.b;
                aVar.getClass();
                Ze.e("ConfigCenter", "receive onChange event from ums");
                aVar.a();
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(com.pantanal.server.content.upkmanage.config.a aVar) {
        super(null);
        this.a = 2;
        this.b = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Tm tm) {
        super(new Handler());
        this.a = 1;
        this.b = tm;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 3:
                com.oplus.systemui.plugins.common.util.o.d("Base", "MaterialLightSettingsManager", "settingsObserver onChange: " + uri, null, 8);
                ((com.oplus.systemui.plugins.seedling.state.k) this.b).i();
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
