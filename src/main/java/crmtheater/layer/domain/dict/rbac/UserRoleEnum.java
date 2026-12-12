package crmtheater.layer.domain.dict.rbac;

import crmtheater.layer.shared.domain.enums.ValueEnum;

public enum UserRoleEnum implements ValueEnum<String> {

    SUPER_ADMIN("super-admin"),
    ADMIN("admin");
    
    private final String value;

    UserRoleEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
