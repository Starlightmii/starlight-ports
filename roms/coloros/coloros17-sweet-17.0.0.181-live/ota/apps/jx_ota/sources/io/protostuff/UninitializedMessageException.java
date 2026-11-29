package io.protostuff;

/* JADX INFO: loaded from: classes2.dex */
public final class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    public final Object targetMessage;
    public final q targetSchema;

    public UninitializedMessageException(n nVar) {
        this(nVar, nVar.a());
    }

    public <T> T getTargetMessage() {
        return (T) this.targetMessage;
    }

    public <T> q getTargetSchema() {
        return this.targetSchema;
    }

    public UninitializedMessageException(Object obj, q qVar) {
        this.targetMessage = obj;
        this.targetSchema = qVar;
    }

    public UninitializedMessageException(String str, n nVar) {
        this(str, nVar, nVar.a());
    }

    public UninitializedMessageException(String str, Object obj, q qVar) {
        super(str);
        this.targetMessage = obj;
        this.targetSchema = qVar;
    }
}
