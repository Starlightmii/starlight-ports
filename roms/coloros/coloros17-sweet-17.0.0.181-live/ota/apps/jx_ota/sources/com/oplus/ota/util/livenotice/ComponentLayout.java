package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
class ComponentLayout extends AreaLayout implements CardSubDataLayout {

    @o7.b("icon")
    private final IconOrProgressWidget mIcon;

    public ComponentLayout(String str, IconOrProgressWidget iconOrProgressWidget, AreaAttr areaAttr) {
        super(str == null ? "t_component" : str, areaAttr);
        this.mIcon = iconOrProgressWidget;
    }

    public IconOrProgressWidget getIcon() {
        return this.mIcon;
    }

    public ComponentLayout(IconOrProgressWidget iconOrProgressWidget) {
        this("t_component", iconOrProgressWidget, null);
    }
}
