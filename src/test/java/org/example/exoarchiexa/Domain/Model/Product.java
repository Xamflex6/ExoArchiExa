package org.example.exoarchiexa.Domain.Model;
import org.apache.commons.codec.binary.Base64;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public class Product {
    @Getter @Setter
    private Integer id;

    @Getter @Setter
    private String name;

    @Getter @Setter
    private String description;

    @Getter @Setter
    private byte[] photo;

    public String photoBase64() {
        return Base64.encodeBase64String(this.photo);
    }

}

