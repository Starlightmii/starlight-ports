package com.oplus.channel.server;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ClientConfig {
    public static final int ALIVE_TYPE_ALWAYS = 2;
    public static final int ALIVE_TYPE_ALWAYS_IMPORTANT = 3;
    public static final int ALIVE_TYPE_CALL = 1;
    public static final int ALIVE_TYPE_DEFAULT = 0;
    public static final Companion Companion = new Companion(null);
    private final int aliveType;
    private final String clientPackage;
    private final boolean isHost;
    private final boolean needKeepAlive;
    private final boolean needNotify;
    private final String providerAuthority;
    private final String serviceComponent;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ClientConfig() {
        this(null, null, null, 0, false, false, false, 127, null);
    }

    public static /* synthetic */ ClientConfig copy$default(ClientConfig clientConfig, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = clientConfig.clientPackage;
        }
        if ((i2 & 2) != 0) {
            str2 = clientConfig.providerAuthority;
        }
        if ((i2 & 4) != 0) {
            str3 = clientConfig.serviceComponent;
        }
        if ((i2 & 8) != 0) {
            i = clientConfig.aliveType;
        }
        if ((i2 & 16) != 0) {
            z = clientConfig.isHost;
        }
        if ((i2 & 32) != 0) {
            z2 = clientConfig.needNotify;
        }
        if ((i2 & 64) != 0) {
            z3 = clientConfig.needKeepAlive;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        boolean z6 = z;
        String str4 = str3;
        return clientConfig.copy(str, str2, str4, i, z6, z4, z5);
    }

    public final String component1() {
        return this.clientPackage;
    }

    public final String component2() {
        return this.providerAuthority;
    }

    public final String component3() {
        return this.serviceComponent;
    }

    public final int component4() {
        return this.aliveType;
    }

    public final boolean component5() {
        return this.isHost;
    }

    public final boolean component6() {
        return this.needNotify;
    }

    public final boolean component7() {
        return this.needKeepAlive;
    }

    public final ClientConfig copy(String clientPackage, String providerAuthority, String serviceComponent, int i, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(clientPackage, "clientPackage");
        Intrinsics.checkNotNullParameter(providerAuthority, "providerAuthority");
        Intrinsics.checkNotNullParameter(serviceComponent, "serviceComponent");
        return new ClientConfig(clientPackage, providerAuthority, serviceComponent, i, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientConfig)) {
            return false;
        }
        ClientConfig clientConfig = (ClientConfig) obj;
        return Intrinsics.areEqual(this.clientPackage, clientConfig.clientPackage) && Intrinsics.areEqual(this.providerAuthority, clientConfig.providerAuthority) && Intrinsics.areEqual(this.serviceComponent, clientConfig.serviceComponent) && this.aliveType == clientConfig.aliveType && this.isHost == clientConfig.isHost && this.needNotify == clientConfig.needNotify && this.needKeepAlive == clientConfig.needKeepAlive;
    }

    public final int getAliveType() {
        return this.aliveType;
    }

    public final String getClientPackage() {
        return this.clientPackage;
    }

    public final boolean getNeedKeepAlive() {
        return this.needKeepAlive;
    }

    public final boolean getNeedNotify() {
        return this.needNotify;
    }

    public final String getProviderAuthority() {
        return this.providerAuthority;
    }

    public final String getServiceComponent() {
        return this.serviceComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iC = a.c(this.aliveType, AbstractC0517rj.b(AbstractC0517rj.b(this.clientPackage.hashCode() * 31, 31, this.providerAuthority), 31, this.serviceComponent), 31);
        boolean z = this.isHost;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iC + r2) * 31;
        boolean z2 = this.needNotify;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (i + r3) * 31;
        boolean z3 = this.needKeepAlive;
        return i2 + (z3 ? 1 : z3);
    }

    public final boolean isHost() {
        return this.isHost;
    }

    public String toString() {
        return "ClientConfig(clientPackage='" + this.clientPackage + "', providerAuthority='" + this.providerAuthority + "', serviceComponent='" + this.serviceComponent + "', aliveType=" + this.aliveType + ", needNotify=" + this.needNotify + ')';
    }

    public ClientConfig(String clientPackage, String providerAuthority, String serviceComponent, int i, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(clientPackage, "clientPackage");
        Intrinsics.checkNotNullParameter(providerAuthority, "providerAuthority");
        Intrinsics.checkNotNullParameter(serviceComponent, "serviceComponent");
        this.clientPackage = clientPackage;
        this.providerAuthority = providerAuthority;
        this.serviceComponent = serviceComponent;
        this.aliveType = i;
        this.isHost = z;
        this.needNotify = z2;
        this.needKeepAlive = z3;
    }

    public /* synthetic */ ClientConfig(String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? true : z3);
    }
}
