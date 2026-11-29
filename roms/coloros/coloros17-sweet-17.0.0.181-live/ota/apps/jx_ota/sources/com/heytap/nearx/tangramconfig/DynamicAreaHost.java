package com.heytap.nearx.tangramconfig;

import androidx.view.e;
import com.heytap.nearx.tangramconfig.api.AreaHost;
import com.heytap.nearx.tangramconfig.impl.AreaHostAdapter;
import com.heytap.nearx.tangramconfig.impl.CountryCodeHandler;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/nearx/tangramconfig/DynamicAreaHost;", "Lcom/heytap/nearx/tangramconfig/api/AreaHost;", "<init>", "()V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "Lkotlin/n;", "onAttach", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "", "getConfigUpdateUrl", "()Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/CloudConfigInnerHost;", "innerHost", "Lcom/heytap/nearx/tangramconfig/CloudConfigInnerHost;", "Companion", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DynamicAreaHost implements AreaHost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int STATE_MATCHED = 1;
    public static final int STATE_SPLICE = 2;
    public static final int STATE_UNMATCHED = 0;
    public static final String TAG = "DynamicAreaHost";
    public static final String TRACK_BOOT_REGION = "ro.boot.regionmark";
    public static final String TRACK_OP_REGION = "ro.vendor.oplus.regionmark";
    private static final String TRACK_REGION;
    public static final String USER_OPLUS_REGION = "persist.sys.oplus.region";
    public static final String USER_OPPO_REGION = "persist.sys.oppo.region";
    public static final String USER_PI_REGION = "ro.oplus.pipeline.region";
    private static final String USER_REGION;
    private static final byte[] WHO_IS_YOUR_LOWER;
    private final CloudConfigInnerHost innerHost = new CloudConfigInnerHost();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/tangramconfig/DynamicAreaHost$Companion;", "", "()V", "STATE_MATCHED", "", "STATE_SPLICE", "STATE_UNMATCHED", "TAG", "", "TRACK_BOOT_REGION", "TRACK_OP_REGION", "TRACK_REGION", "getTRACK_REGION$tangramconfig_area_release", "()Ljava/lang/String;", "USER_OPLUS_REGION", "USER_OPPO_REGION", "USER_PI_REGION", "USER_REGION", "getUSER_REGION$tangramconfig_area_release", "WHO_IS_YOUR_LOWER", "", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String getTRACK_REGION$tangramconfig_area_release() {
            return DynamicAreaHost.TRACK_REGION;
        }

        public final String getUSER_REGION$tangramconfig_area_release() {
            return DynamicAreaHost.USER_REGION;
        }

        private Companion() {
        }
    }

    static {
        byte[] bArr = {111, 112, 112, 111};
        WHO_IS_YOUR_LOWER = bArr;
        StringBuilder sb2 = new StringBuilder("persist.sys.");
        Charset charset = c.f10965a;
        USER_REGION = e.p(sb2, new String(bArr, charset), ".region");
        TRACK_REGION = "ro." + new String(bArr, charset) + ".regionmark";
    }

    @Override // com.heytap.nearx.tangramconfig.api.AreaHost
    /* JADX INFO: renamed from: getConfigUpdateUrl */
    public String getConfigUrl() {
        return this.innerHost.getConfigUrl();
    }

    @Override // com.heytap.nearx.tangramconfig.api.AreaHost
    public void onAttach(TangramConfigCtrl cloudConfig) throws IOException {
        j.g(cloudConfig, "cloudConfig");
        cloudConfig.registerAnnotationParser(CountryCodeHandler.INSTANCE.getDEFAULT_PARSER());
        cloudConfig.appendEntityAdapter(0, AreaHostAdapter.INSTANCE.getFACTORY());
        this.innerHost.onAttach(cloudConfig);
    }
}
