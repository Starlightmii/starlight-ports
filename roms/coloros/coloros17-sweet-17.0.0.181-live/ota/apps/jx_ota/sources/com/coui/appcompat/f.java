package com.coui.appcompat;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3600a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Handler handler, int i9) {
        super(handler);
        this.f3600a = i9;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        switch (this.f3600a) {
            case 3:
                super.onChange(z10);
                int i9 = d3.a.f8479a;
                throw null;
            case 4:
                super.onChange(z10);
                Context context = v8.d.f13389e;
                if (context != null) {
                    if ("1".equals(Settings.System.getString(context.getContentResolver(), "log_switch_type"))) {
                        v8.d.m(2);
                        return;
                    } else {
                        v8.d.l();
                        return;
                    }
                }
                return;
            default:
                super.onChange(z10);
                return;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10, Uri uri) {
        switch (this.f3600a) {
            case 0:
                super.onChange(z10, uri);
                Context context = g.f3611m;
                if (context != null && (g.f3613o & 16) == 16) {
                    g.k(16, context);
                    break;
                }
                break;
            case 1:
                super.onChange(z10, uri);
                Context context2 = g.f3611m;
                if (context2 != null) {
                    if (g.f3602b.equals(uri)) {
                        g.k(1, context2);
                    } else if (g.c.equals(uri)) {
                        g.k(g.f3613o & 18, context2);
                    }
                }
                break;
            case 2:
                super.onChange(z10, uri);
                Context context3 = g.f3611m;
                if (context3 != null) {
                    if (g.f3603e.equals(uri)) {
                        g.j(512);
                    } else if (g.d.equals(uri)) {
                        g.j(256);
                    }
                    g.k(1, context3);
                    g.k(g.f3613o & 18, context3);
                }
                break;
            default:
                super.onChange(z10, uri);
                break;
        }
    }
}
