package f2;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    default int getTargetHeight() {
        return 0;
    }

    default int getTargetWidth() {
        return 0;
    }

    void onScaleUpdate(float f3);
}
