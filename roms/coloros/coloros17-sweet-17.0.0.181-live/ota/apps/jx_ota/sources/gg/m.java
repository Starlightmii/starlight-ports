package gg;

import java.io.IOException;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends dg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f9277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f9279h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(String str, q qVar, int i9, Object obj, int i10) {
        super(str, true);
        this.f9276e = i10;
        this.f9277f = qVar;
        this.f9278g = i9;
        this.f9279h = obj;
    }

    @Override // dg.a
    public final long a() {
        switch (this.f9276e) {
            case 0:
                this.f9277f.f9295p.getClass();
                try {
                    this.f9277f.D.g(this.f9278g, ErrorCode.CANCEL);
                    synchronized (this.f9277f) {
                        this.f9277f.F.remove(Integer.valueOf(this.f9278g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            case 1:
                this.f9277f.f9295p.getClass();
                try {
                    this.f9277f.D.g(this.f9278g, ErrorCode.CANCEL);
                    synchronized (this.f9277f) {
                        this.f9277f.F.remove(Integer.valueOf(this.f9278g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
            default:
                q qVar = this.f9277f;
                try {
                    int i9 = this.f9278g;
                    ErrorCode statusCode = (ErrorCode) this.f9279h;
                    qVar.getClass();
                    kotlin.jvm.internal.j.g(statusCode, "statusCode");
                    qVar.D.g(i9, statusCode);
                    return -1L;
                } catch (IOException e3) {
                    qVar.b(e3);
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, q qVar, int i9, List list, boolean z10) {
        super(str, true);
        this.f9276e = 0;
        this.f9277f = qVar;
        this.f9278g = i9;
        this.f9279h = list;
    }
}
