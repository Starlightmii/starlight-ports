package androidx.recyclerview.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MultipleChoiceDragSelectionProcessor$ModeType {
    public static final MultipleChoiceDragSelectionProcessor$ModeType FirstItemDependent;
    public static final MultipleChoiceDragSelectionProcessor$ModeType FirstItemDependentToggleAndUndo;
    public static final MultipleChoiceDragSelectionProcessor$ModeType Simple;
    public static final MultipleChoiceDragSelectionProcessor$ModeType ToggleAndUndo;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ MultipleChoiceDragSelectionProcessor$ModeType[] f2001a;

    static {
        MultipleChoiceDragSelectionProcessor$ModeType multipleChoiceDragSelectionProcessor$ModeType = new MultipleChoiceDragSelectionProcessor$ModeType("Simple", 0);
        Simple = multipleChoiceDragSelectionProcessor$ModeType;
        MultipleChoiceDragSelectionProcessor$ModeType multipleChoiceDragSelectionProcessor$ModeType2 = new MultipleChoiceDragSelectionProcessor$ModeType("ToggleAndUndo", 1);
        ToggleAndUndo = multipleChoiceDragSelectionProcessor$ModeType2;
        MultipleChoiceDragSelectionProcessor$ModeType multipleChoiceDragSelectionProcessor$ModeType3 = new MultipleChoiceDragSelectionProcessor$ModeType("FirstItemDependent", 2);
        FirstItemDependent = multipleChoiceDragSelectionProcessor$ModeType3;
        MultipleChoiceDragSelectionProcessor$ModeType multipleChoiceDragSelectionProcessor$ModeType4 = new MultipleChoiceDragSelectionProcessor$ModeType("FirstItemDependentToggleAndUndo", 3);
        FirstItemDependentToggleAndUndo = multipleChoiceDragSelectionProcessor$ModeType4;
        f2001a = new MultipleChoiceDragSelectionProcessor$ModeType[]{multipleChoiceDragSelectionProcessor$ModeType, multipleChoiceDragSelectionProcessor$ModeType2, multipleChoiceDragSelectionProcessor$ModeType3, multipleChoiceDragSelectionProcessor$ModeType4};
    }

    public static MultipleChoiceDragSelectionProcessor$ModeType valueOf(String str) {
        return (MultipleChoiceDragSelectionProcessor$ModeType) Enum.valueOf(MultipleChoiceDragSelectionProcessor$ModeType.class, str);
    }

    public static MultipleChoiceDragSelectionProcessor$ModeType[] values() {
        return (MultipleChoiceDragSelectionProcessor$ModeType[]) f2001a.clone();
    }
}
