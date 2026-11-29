package j6;

import android.os.Handler;
import android.os.Message;
import androidx.view.e;
import com.google.android.datatransport.runtime.dagger.internal.c;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f10354a;

    public b(c cVar) {
        this.f10354a = cVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        c cVar = this.f10354a;
        e.y(message.obj);
        synchronized (cVar.f4939a) {
            throw null;
        }
    }
}
