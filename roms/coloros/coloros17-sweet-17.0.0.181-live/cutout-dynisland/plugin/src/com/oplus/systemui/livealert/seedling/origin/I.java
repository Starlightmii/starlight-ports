package com.oplus.systemui.livealert.seedling.origin;

import android.content.BroadcastReceiver;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.UserHandle;
import com.android.systemui.plugins.OplusPluginDependency;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.statusbar.UserProxy;
import com.oplus.channel.server.IUserContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I implements IUserContext {
    public Context a;
    public final int b;
    public final UserProxy c;
    public final H d;

    public I(Context userContext, int i) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        this.a = userContext;
        this.b = i;
        com.oplus.systemui.livealert.seedling.common.b.b.m();
        Object obj = OplusPluginDependency.get((Plugin) null, UserProxy.class);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.c = (UserProxy) obj;
        this.d = new H();
    }

    @Override // com.oplus.channel.server.IUserContext
    public final ContentProviderClient acquireUnstableContentProviderClient(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.c.acquireUnstableContentProviderClient(this.a, this.b, uri);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void bindService(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.c.bindService(this.a, this.b, intent, this.d);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final Context getContext() {
        return this.a;
    }

    @Override // com.oplus.channel.server.IUserContext
    public final UserHandle getUserHandle() {
        return this.c.getUserHandle(this.b);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final int getUserId() {
        return this.b;
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void notifyChange(Uri uri, ContentObserver contentObserver) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.c.notifyChange(this.a, this.b, uri, contentObserver);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void registerContentObserver(Uri uri, boolean z, ContentObserver observer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.registerContentObserver(this.a, this.b, uri, z, observer);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void registerReceiver(BroadcastReceiver receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.c.registerReceiver(this.a, this.b, receiver);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void sendBroadcast(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.c.sendBroadcast(this.a, this.b, intent);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.a = context;
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void startActivity(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.c.startActivity(this.a, this.b, intent);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void startService(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.c.startService(this.a, this.b, intent);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void unbindService(ServiceConnection conn) {
        Intrinsics.checkNotNullParameter(conn, "conn");
        this.c.unbindService(this.a, this.b, conn);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void unregisterContentObserver(ContentObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.unregisterContentObserver(this.a, this.b, observer);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void unregisterReceiver(BroadcastReceiver receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.c.unregisterReceiver(this.a, this.b, receiver);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final ContentProviderClient acquireUnstableContentProviderClient(String providerAuthority) {
        Intrinsics.checkNotNullParameter(providerAuthority, "providerAuthority");
        return this.c.acquireUnstableContentProviderClient(this.a, this.b, providerAuthority);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void bindService(Intent intent, ServiceConnection conn, int i) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(conn, "conn");
        this.c.bindService(this.a, this.b, intent, conn, i);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void notifyChange(Uri uri, ContentObserver contentObserver, int i) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.c.notifyChange(this.a, this.b, uri, contentObserver, i);
    }

    @Override // com.oplus.channel.server.IUserContext
    public final void registerReceiver(BroadcastReceiver receiver, IntentFilter filter) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.c.registerReceiver(this.a, this.b, receiver, filter);
    }
}
