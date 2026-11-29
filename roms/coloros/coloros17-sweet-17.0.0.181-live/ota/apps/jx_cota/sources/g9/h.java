package g9;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6103a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6104b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b4.d f6105c = new b4.d();
    public final b4.d d = new b4.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b4.d f6106e = new b4.d(1.0f, 1.0f, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b4.d f6107f = new b4.d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b4.d f6108g;

    public h() {
        b4.d dVar = new b4.d(2);
        dVar.f2545b = 0.0f;
        dVar.f2546c = 0.0f;
        this.f6108g = dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UIItem{mTarget=null, size=( ");
        sb.append(this.f6103a);
        sb.append(",");
        sb.append(this.f6104b);
        sb.append("), startPos =:");
        sb.append(this.d);
        sb.append(", startVel =:");
        b4.d dVar = this.f6107f;
        sb.append(dVar);
        sb.append(", mMoveTarget =:");
        sb.append(this.f6105c);
        sb.append(", mStartScale =:");
        sb.append(this.f6106e);
        sb.append(", mStartVelocity =:");
        sb.append(dVar);
        sb.append(", mTransform =:");
        sb.append(this.f6108g);
        sb.append("}@");
        sb.append(hashCode());
        return sb.toString();
    }
}
