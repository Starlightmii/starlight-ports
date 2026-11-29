package androidx.recyclerview.widget;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class MultipleChoiceDragSelectionProcessor implements MultipleChoiceDragSelectTouchListener.OnAdvancedDragSelectListener {
    private boolean firstWasSelected;
    private HashSet<Integer> originalSelection;
    private ISelectionHandler selectionHandler;
    private boolean checkSelectionState = false;
    private ModeType mModeType = ModeType.Simple;
    private ISelectionStartFinishedListener startFinishedListener = null;

    public interface ISelectionHandler {
        Set<Integer> getSelection();

        boolean isSelected(int i);

        void updateSelection(int i, int i2, boolean z, boolean z2);
    }

    public interface ISelectionStartFinishedListener {
        void onSelectionFinished(int i);

        void onSelectionStarted(int i, boolean z);
    }

    public enum ModeType {
        Simple,
        ToggleAndUndo,
        FirstItemDependent,
        FirstItemDependentToggleAndUndo
    }

    public MultipleChoiceDragSelectionProcessor(ISelectionHandler iSelectionHandler) {
        this.selectionHandler = iSelectionHandler;
    }

    private void checkedUpdateSelection(int i, int i2, boolean z) {
        if (!this.checkSelectionState) {
            this.selectionHandler.updateSelection(i, i2, z, false);
            return;
        }
        while (i <= i2) {
            if (this.selectionHandler.isSelected(i) != z) {
                this.selectionHandler.updateSelection(i, i, z, false);
            }
            i++;
        }
    }

    @Override // androidx.recyclerview.widget.MultipleChoiceDragSelectTouchListener.OnDragSelectListener
    public void onSelectChange(int i, int i2, boolean z) {
        boolean zContains;
        int iOrdinal = this.mModeType.ordinal();
        boolean z2 = false;
        if (iOrdinal == 0) {
            if (this.checkSelectionState) {
                checkedUpdateSelection(i, i2, z);
                return;
            } else {
                this.selectionHandler.updateSelection(i, i2, z, false);
                return;
            }
        }
        if (iOrdinal == 1) {
            while (i <= i2) {
                boolean zContains2 = this.originalSelection.contains(Integer.valueOf(i));
                if (z) {
                    zContains2 = !zContains2;
                }
                checkedUpdateSelection(i, i, zContains2);
                i++;
            }
            return;
        }
        if (iOrdinal == 2) {
            if (!z) {
                z2 = this.firstWasSelected;
            } else if (!this.firstWasSelected) {
                z2 = true;
            }
            checkedUpdateSelection(i, i2, z2);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        while (i <= i2) {
            if (z) {
                zContains = !this.firstWasSelected;
            } else {
                zContains = this.originalSelection.contains(Integer.valueOf(i));
            }
            checkedUpdateSelection(i, i, zContains);
            i++;
        }
    }

    @Override // androidx.recyclerview.widget.MultipleChoiceDragSelectTouchListener.OnAdvancedDragSelectListener
    public void onSelectionFinished(int i) {
        this.originalSelection = null;
        ISelectionStartFinishedListener iSelectionStartFinishedListener = this.startFinishedListener;
        if (iSelectionStartFinishedListener != null) {
            iSelectionStartFinishedListener.onSelectionFinished(i);
        }
    }

    @Override // androidx.recyclerview.widget.MultipleChoiceDragSelectTouchListener.OnAdvancedDragSelectListener
    public void onSelectionStarted(int i) {
        this.originalSelection = new HashSet<>();
        Set<Integer> selection = this.selectionHandler.getSelection();
        if (selection != null) {
            this.originalSelection.addAll(selection);
        }
        this.firstWasSelected = this.originalSelection.contains(Integer.valueOf(i));
        int iOrdinal = this.mModeType.ordinal();
        if (iOrdinal == 0) {
            this.selectionHandler.updateSelection(i, i, true, true);
        } else if (iOrdinal == 1) {
            this.selectionHandler.updateSelection(i, i, !this.originalSelection.contains(Integer.valueOf(i)), true);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            this.selectionHandler.updateSelection(i, i, !this.firstWasSelected, true);
        }
        ISelectionStartFinishedListener iSelectionStartFinishedListener = this.startFinishedListener;
        if (iSelectionStartFinishedListener != null) {
            iSelectionStartFinishedListener.onSelectionStarted(i, this.firstWasSelected);
        }
    }

    public MultipleChoiceDragSelectionProcessor setCheckSelectionState(boolean z) {
        this.checkSelectionState = z;
        return this;
    }

    public MultipleChoiceDragSelectionProcessor setModeType(ModeType modeType) {
        this.mModeType = modeType;
        return this;
    }

    public MultipleChoiceDragSelectionProcessor withStartFinishedListener(ISelectionStartFinishedListener iSelectionStartFinishedListener) {
        this.startFinishedListener = iSelectionStartFinishedListener;
        return this;
    }
}
