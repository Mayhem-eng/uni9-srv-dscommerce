package br.com.devsuperior.dscommerce.application.domain;

import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import br.com.devsuperior.dscommerce.application.domain.exception.DomainException;

import java.time.LocalDate;

public class User {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private LocalDate birthDate;

    private String password;

    private Role role;

//    public User(){}

    public User(Long id, String name, String email, String phone, LocalDate birthDate, String password, Role role) {
        validateName(name);
        validateEmail(email);
        validateAge(birthDate);
        validatePassword(password);
        validatePhoneNumber(phone);


        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.birthDate = birthDate;
        this.password = password;
        this.role = (role != null) ? role : Role.USER;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("Name e null ou vazio");
        }

        if(name.matches("\\d+")){
            throw new DomainException("O nome náo pode conter apenas numeros");
        }

    }

    private void validateAge(LocalDate birthDate) {
        if (birthDate == null || birthDate.isAfter(LocalDate.now().minusYears(18))) {
            throw new DomainException("O usuário deve ter pelo menos 18 anos.");
        }
    }

    private void validateEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new DomainException("E-mail inválido.");
        }
    }

    public boolean isAdmin() {
        return this.role == Role.ADMIN;
    }

    // Método de negócio para troca de senha segura
    public void updatePassword(String newPassword) {
        if (newPassword.length() < 8) {
            throw new DomainException("A senha deve ter no mínimo 8 caracteres.");
        }
        // Logica adicional de criptografia seria tratada via serviço,
        // mas a regra de negócio reside aqui.
    }

    public void validatePassword(String password) {
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*(),.?\":{}|<>]).{8,24}$";

        if (password == null || !password.matches(regex)) {
            throw new DomainException("A senha deve ter entre 8 e 24 caracteres, " +
                    "incluindo letras maiúsculas, minúsculas e caracteres especiais.");
        }
    }

    public void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 11) {
            throw new DomainException("Phone deve ter pelo menos 11 caracteres.");
        }

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
