package br.com.devsuperior.dscommerce.application.domain.enums;

public enum Role {

    USER("USER"),
    ADMIN("ADMIN");

    private String authority;

    Role(String authority) {
        this.authority = authority;
    }

    public String getAuthority() {
        return authority;
    }
}
