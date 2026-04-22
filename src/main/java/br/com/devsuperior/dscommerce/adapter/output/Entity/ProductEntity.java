package br.com.devsuperior.dscommerce.adapter.output.Entity;

import br.com.devsuperior.dscommerce.application.domain.Product;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "TB_PRODUCT")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double price;

    private String imgUrl;

    @OneToMany(fetch = FetchType.LAZY)
    private List<CategoryEntity> categories;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public List<CategoryEntity> getCategories() {
        return categories;
    }

    public void setCategories(List<CategoryEntity> categories) {
        this.categories = categories;
    }

    public ProductEntity atualizarProduto(Product product) {
        if(product.getName() != null) {
            this.name = product.getName();
        }
        if(product.getDescription() != null) {
            this.description = product.getDescription();
        }
        if(product.getPrice() != null) {
            this.price = product.getPrice();
        }
        if(product.getImgUrl() != null) {
            this.imgUrl = product.getImgUrl();
        }

        return this;
    }


}
