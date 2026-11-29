package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface e extends t {
    default void onCreate(u uVar) {
        ka.i.e(uVar, "owner");
    }

    default void onDestroy(u uVar) {
    }

    default void onPause(u uVar) {
        ka.i.e(uVar, "owner");
    }

    default void onResume(u uVar) {
        ka.i.e(uVar, "owner");
    }

    default void onStart(u uVar) {
        ka.i.e(uVar, "owner");
    }

    default void onStop(u uVar) {
        ka.i.e(uVar, "owner");
    }
}
