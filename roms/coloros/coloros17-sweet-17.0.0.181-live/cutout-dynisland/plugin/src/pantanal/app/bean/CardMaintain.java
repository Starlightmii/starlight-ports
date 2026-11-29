package pantanal.app.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class CardMaintain {
    private String description;
    private String style;

    /* JADX WARN: Multi-variable type inference failed */
    public CardMaintain() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CardMaintain copy$default(CardMaintain cardMaintain, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardMaintain.style;
        }
        if ((i & 2) != 0) {
            str2 = cardMaintain.description;
        }
        return cardMaintain.copy(str, str2);
    }

    public final String component1() {
        return this.style;
    }

    public final String component2() {
        return this.description;
    }

    public final CardMaintain copy(String style, String description) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(description, "description");
        return new CardMaintain(style, description);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardMaintain)) {
            return false;
        }
        CardMaintain cardMaintain = (CardMaintain) obj;
        return Intrinsics.areEqual(this.style, cardMaintain.style) && Intrinsics.areEqual(this.description, cardMaintain.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getStyle() {
        return this.style;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.style.hashCode() * 31);
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.style = str;
    }

    public String toString() {
        return "CardMaintain(style=" + this.style + ", description=" + this.description + ")";
    }

    public CardMaintain(String style, String description) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(description, "description");
        this.style = style;
        this.description = description;
    }

    public /* synthetic */ CardMaintain(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
