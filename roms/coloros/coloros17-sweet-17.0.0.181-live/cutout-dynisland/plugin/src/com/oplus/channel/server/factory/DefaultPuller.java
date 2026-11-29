package com.oplus.channel.server.factory;

import android.content.Context;
import android.net.Uri;
import com.oplus.channel.server.IClientPuller;
import com.oplus.channel.server.IUserContext;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.ServerDI;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultPuller implements IClientPuller {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DefaultPuller";
    private final String clientName;
    private final String contentUrl;
    private final InterfaceC0206ge context$delegate;
    private final String serverAuthority;
    private final IUserContext userContext;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DefaultPuller(String serverAuthority, String clientName) {
        Object value;
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        this.serverAuthority = serverAuthority;
        this.clientName = clientName;
        ServerDI serverDI = ServerDI.INSTANCE;
        if (serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            throw new IllegalStateException("the class are not injected");
        }
        InterfaceC0206ge interfaceC0206ge = serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
        if (interfaceC0206ge == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.server.utils.ServerDI.injectSingle>");
        }
        this.context$delegate = interfaceC0206ge;
        try {
            if (serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(IUserContext.class)) == null) {
                throw new IllegalStateException("the class are not injected");
            }
            InterfaceC0206ge interfaceC0206ge2 = serverDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(IUserContext.class));
            if (interfaceC0206ge2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.server.utils.ServerDI.injectSingle>");
            }
            value = interfaceC0206ge2.getValue();
            this.userContext = (IUserContext) value;
            this.contentUrl = Intrinsics.stringPlus("content://", this.serverAuthority);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                LogUtil.d(ServerDI.TAG, Intrinsics.stringPlus("injectNullable：iUserContext exception ", thA.getMessage()));
            }
            value = null;
        }
    }

    private final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    @Override // com.oplus.channel.server.IClientPuller
    public void destroy() {
    }

    @Override // com.oplus.channel.server.IClientPuller
    public String getClientName() {
        return this.clientName;
    }

    @Override // com.oplus.channel.server.IClientPuller
    public boolean pullClient(boolean z, Object obj) {
        Unit unit;
        LogUtil.d(TAG, "fetchClient:NONE shouldForceFetch = [" + z + "] clientName = [" + getClientName() + ']');
        StringBuilder sb = new StringBuilder();
        sb.append(this.contentUrl);
        sb.append("/pull/");
        sb.append(getClientName());
        String string = sb.toString();
        IUserContext iUserContext = this.userContext;
        if (iUserContext == null) {
            unit = null;
        } else {
            Uri uri = Uri.parse(string);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(uri)");
            iUserContext.notifyChange(uri, null);
            unit = Unit.a;
        }
        if (unit == null) {
            getContext().getContentResolver().notifyChange(Uri.parse(string), null);
        }
        return !z;
    }
}
