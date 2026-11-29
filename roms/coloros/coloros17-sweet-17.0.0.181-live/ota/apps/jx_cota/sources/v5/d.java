package v5;

import android.os.HandlerThread;
import androidx.appcompat.app.g0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9845e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i7) {
        super(3);
        this.f9845e = i7;
    }

    @Override // androidx.appcompat.app.g0
    public final HandlerThread e() {
        switch (this.f9845e) {
            case 0:
                return new HandlerThread("COUIAudioWorkHandler", -16);
            default:
                return new HandlerThread("COUIDefaultWorkHandler", 0);
        }
    }
}
