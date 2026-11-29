package defpackage;

import com.oplus.app.IOplusProtectConnection;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class bg extends IOplusProtectConnection.Stub {
    public final void onError(int i) {
        nb.a("UpdateApplication", "addStageProtectInfo error");
    }

    public final void onSuccess() {
        nb.a("UpdateApplication", "addStageProtectInfo success");
    }

    public final void onTimeout() {
        nb.a("UpdateApplication", "addStageProtectInfo timeout");
    }
}
