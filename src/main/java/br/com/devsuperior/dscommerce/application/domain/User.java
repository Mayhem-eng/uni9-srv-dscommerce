package br.com.devsuperior.dscommerce.application.domain;

import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import br.com.devsuperior.dscommerce.application.domain.exception.DomainException;

import java.time.LocalDate;
import java.util.Set;

public class User {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private LocalDate birthDate;

    private String password;

    private Set<Role> role;

    public User(){}

    public User(Long id, String name, String email, String phone, LocalDate birthDate, String password, Set<Role> role) {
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
        this.role = (role != null) ? role : Set.of(Role.USER);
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
        return this.role.contains(Role.ADMIN);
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

        if (password == null) {
            throw new DomainException("A senha não pode ser nula.");
        }

        if (password.startsWith("$2a$") || password.startsWith("$2b$")) {
            if (password.length() > 255) {
                throw new DomainException("O hash da senha excede o limite do banco de dados.");
            }
        } else {
            if (password.length() < 8 || password.length() > 72) {
                throw new DomainException("A senha deve ter entre 8 e 72 caracteres.");
            }
        }
    }

    public void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 11) {
            throw new DomainException("Phone deve ter pelo menos 11 caracteres.");
        }

    }

    public void updateUser(User user) {

        if(user.getName() != null){
            validateName(user.name);
            this.name = user.name;
        }

        if(user.getEmail() != null){
            validateEmail(user.email);
            this.email = user.email;
        }

        if(user.getPhone() != null){
            validatePhoneNumber(user.phone);
            this.phone = user.phone;
        }

        if(user.getBirthDate() != null){
            validateAge(user.getBirthDate());
            this.birthDate = user.birthDate;
        }

        if(user.getPassword() != null){
            validatePassword(user.password);
            this.password = user.password;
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

    public Set<Role> getRole() {
        return role;
    }

    public void setRole(Set<Role> role) {
        this.role = role;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    public void setPhone(String phone) {
        validatePhoneNumber(phone);
        this.phone = phone;
    }

    public void setBirthDate(LocalDate birthDate) {
        validateAge(birthDate);
        this.birthDate = birthDate;
    }

    public void setPassword(String password) {
        validatePassword(password);
        this.password = password;
    }

}
