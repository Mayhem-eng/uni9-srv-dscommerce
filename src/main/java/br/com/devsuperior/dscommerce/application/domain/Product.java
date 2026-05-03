package br.com.devsuperior.dscommerce.application.domain;

import br.com.devsuperior.dscommerce.application.domain.exception.DomainException;

import java.util.List;


public class Product {

    private Long id;

    private  String name;

    private  String description;

    private Double price;

    private String imgUrl;

    private Category category;

    public Product() {
    }

    public Product(Long id, String name, String description, Double price, String imgUrl, Category category) {
        validateName(name);
        validatePrice(price);
        validateImgUrl(imgUrl);

        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgUrl = imgUrl;
        this.category = category;
    }

    private void validadeCategory(List<Category> categories) {
        if(categories == null || categories.isEmpty()) {
            throw new DomainException("Todo produto deve pertencer a uma categoria");
        }
    }

    // Regra de Domínio: O preço nunca pode ser inferior a 0.01
    private void validatePrice(Double price) {
        if (price == null || price < 0.01) {
            throw new DomainException("O preço do produto deve ser positivo.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("O nome do produto é obrigatório.");
        }
    }

    private void validateImgUrl(String imgUrl) {
        if (imgUrl == null || imgUrl.isBlank()) {
            throw new DomainException("Imagem do produto e obrigatoria");
        }
    }

    // Comportamento: Aplicar um cupom de desconto
    public void applyDiscount(Double percentage) {
        if (percentage > 80.0) {
            throw new DomainException("Desconto não pode ser superior a 80%.");
        }
        setPrice(this.price * (1 - (percentage / 100)));
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        validatePrice(price);
        this.price = price;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImgUrl(String imgUrl) {
        validateImgUrl(imgUrl);
        this.imgUrl = imgUrl;
    }


    public String getImgUrl() {
        return imgUrl;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Product updateProduct(Product product){
        validateName(product.getName());
        validatePrice(product.getPrice());

        this.name = product.getName();
        this.price = product.getPrice();

        if(product.description != null){
            this.description = product.getDescription();
        }
        if(product.imgUrl != null){
            this.imgUrl = product.getImgUrl();
        }

        return this;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", imgUrl='" + imgUrl + '\'' +
                ", category=" + category +
                '}';
    }
}
