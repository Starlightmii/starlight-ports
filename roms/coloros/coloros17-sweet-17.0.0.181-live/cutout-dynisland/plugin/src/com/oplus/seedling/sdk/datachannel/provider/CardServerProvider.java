package com.oplus.seedling.sdk.datachannel.provider;

import android.os.Bundle;
import com.oplus.channel.server.provider.ChannelServerProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CardServerProvider extends ChannelServerProvider {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "CardServerProvider";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String authority, String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        return super.call(authority, method, str, bundle);
    }
}
