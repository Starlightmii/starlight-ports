package pantanal.app;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface ILifecycle {
    void onCreate();

    void onDestroy();

    void onHide();

    void onShow();

    void onShow(Bundle bundle);
}
