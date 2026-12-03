package classwork.objects;

import java.util.Objects;

public class User implements Cloneable {

    private int id;
    private String name;
    private int age;
    private Product product;

    public User(int id, String name, int age, Product product) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }

    @Override
    public User clone() {
        try {
            User cloned = (User) super.clone();
            cloned.product = product.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if ( !(obj instanceof User) ) { return false; }
//
//        User other = (User) obj;
//        return id == other.id;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, name);
//    }

    @Override
    public String toString() {
        return "User : " + name + " | " + age;
    }
}
