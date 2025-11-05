package org.test.repository.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user")
public class UserDO {
    public String name;
    public String id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
