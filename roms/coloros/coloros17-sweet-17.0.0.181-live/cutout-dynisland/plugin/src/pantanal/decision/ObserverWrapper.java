package pantanal.decision;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ObserverWrapper<T> {
    void onListChanged(List<? extends T> list);
}
