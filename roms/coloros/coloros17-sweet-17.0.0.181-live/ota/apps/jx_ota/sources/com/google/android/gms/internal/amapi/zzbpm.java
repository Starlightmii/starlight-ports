package com.google.android.gms.internal.amapi;

import com.google.common.base.e0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbpm implements zzbbe {
    private final e0 zzc;
    private static final Logger zza = Logger.getLogger(zzbpm.class.getName());
    private static final zzbpk zzd = new zzbpk();
    private static final e0 zzb = new zzbpl();

    public zzbpm() {
        e0 e0Var = zzb;
        zzbpk zzbpkVar = zzd;
        e0Var.getClass();
        this.zzc = e0Var;
        zzbpkVar.getClass();
    }

    private final zzbbd zzc(InetSocketAddress inetSocketAddress) throws IOException {
        try {
            URI uri = new URI("https", null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
            ProxySelector proxySelector = (ProxySelector) this.zzc.get();
            if (proxySelector == null) {
                zza.logp(Level.FINE, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "proxy selector is null, so continuing without proxy lookup");
                return null;
            }
            List<Proxy> listSelect = proxySelector.select(uri);
            if (listSelect.size() > 1) {
                zza.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "More than 1 proxy detected, gRPC will select the first one");
            }
            Proxy proxy = listSelect.get(0);
            if (proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
            PasswordAuthentication passwordAuthenticationZza = zzbpk.zza(inetSocketAddress2.getHostString(), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort(), "https", "", null);
            if (inetSocketAddress2.isUnresolved()) {
                inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
            }
            zzaxl zzaxlVarZza = zzaxn.zza();
            zzaxlVarZza.zzc(inetSocketAddress);
            zzaxlVarZza.zzb(inetSocketAddress2);
            if (passwordAuthenticationZza == null) {
                return zzaxlVarZza.zze();
            }
            zzaxlVarZza.zzd(passwordAuthenticationZza.getUserName());
            zzaxlVarZza.zza(passwordAuthenticationZza.getPassword() != null ? new String(passwordAuthenticationZza.getPassword()) : null);
            return zzaxlVarZza.zze();
        } catch (URISyntaxException e3) {
            zza.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e3);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbe
    @Nullable
    public final zzbbd zza(SocketAddress socketAddress) throws IOException {
        if (socketAddress instanceof InetSocketAddress) {
            return zzc((InetSocketAddress) socketAddress);
        }
        return null;
    }
}
