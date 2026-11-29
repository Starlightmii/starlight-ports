package com.oplus.systemui.livealert.seedling.source;

import pantanal.app.manager.provider.PantanalClientProvider;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingServerProvider extends PantanalClientProvider {
    public static final d Companion = new d();
    public static final String PROVIDER_AUTHORITY = "com.oplus.card.server.systemui.provider";
    public static final String TAG = "SeedlingCardServerProvider";

    @Override // pantanal.app.manager.provider.PantanalClientProvider, com.oplus.channel.server.provider.ChannelServerProvider
    public String getAuthority() {
        return PROVIDER_AUTHORITY;
    }

    @Override // pantanal.app.manager.provider.PantanalClientProvider
    public String providerAuthority() {
        return PROVIDER_AUTHORITY;
    }
}
