package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i9, kotlin.reflect.d dVar, String str, String str2) {
        super(i9, CallableReference.NO_RECEIVER, ((d) dVar).a(), str, str2, !(dVar instanceof kotlin.reflect.c) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i9, Class cls, String str, String str2, int i10) {
        super(i9, CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    public FunctionReferenceImpl(int i9, Object obj, Class cls, String str, String str2, int i10) {
        super(i9, obj, cls, str, str2, i10);
    }
}
