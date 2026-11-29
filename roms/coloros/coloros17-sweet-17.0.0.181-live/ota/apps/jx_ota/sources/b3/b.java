package b3;

import android.os.HandlerThread;
import androidx.appcompat.app.a0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2609e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i9) {
        super(2);
        this.f2609e = i9;
    }

    @Override // androidx.appcompat.app.a0
    public final HandlerThread f() {
        switch (this.f2609e) {
            case 0:
                return new HandlerThread("COUIAudioWorkHandler", -16);
            default:
                return new HandlerThread("COUIDefaultWorkHandler", 0);
        }
    }
}
