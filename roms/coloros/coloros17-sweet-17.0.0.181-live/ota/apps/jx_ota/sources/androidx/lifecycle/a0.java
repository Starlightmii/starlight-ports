package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Lifecycle$State f1811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f1812b;

    public final void a(y yVar, Lifecycle$Event lifecycle$Event) {
        Lifecycle$State targetState = lifecycle$Event.getTargetState();
        Lifecycle$State lifecycle$State = this.f1811a;
        if (targetState != null && targetState.compareTo(lifecycle$State) < 0) {
            lifecycle$State = targetState;
        }
        this.f1811a = lifecycle$State;
        this.f1812b.onStateChanged(yVar, lifecycle$Event);
        this.f1811a = targetState;
    }
}
