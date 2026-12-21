package com.meripick.portal.modules.social.enums;

public enum SocialChannelStatus {
    ACTIVE,
    PAUSED,
    EXPIRED,
    DISCONNECTED;

    public boolean matches(String value) {
        return value != null && name().equalsIgnoreCase(value.trim());
    }
}
