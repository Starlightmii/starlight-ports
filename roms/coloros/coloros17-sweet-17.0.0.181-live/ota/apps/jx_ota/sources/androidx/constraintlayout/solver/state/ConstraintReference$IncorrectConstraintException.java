package androidx.constraintlayout.solver.state;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ConstraintReference$IncorrectConstraintException extends Exception {
    private final ArrayList<String> mErrors;
    final /* synthetic */ a this$0;

    public ConstraintReference$IncorrectConstraintException(a aVar, ArrayList<String> arrayList) {
        this.mErrors = arrayList;
    }

    public ArrayList<String> getErrors() {
        return this.mErrors;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "IncorrectConstraintException: " + this.mErrors.toString();
    }
}
