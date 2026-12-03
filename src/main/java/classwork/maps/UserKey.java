package classwork.maps;

public class UserKey {

    Integer id;

    UserKey(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof UserKey)) return false;
        UserKey other = (UserKey) obj;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        int idHashCode = id.hashCode();
        System.out.println("Hashcode with id : " + id + " equal to " + idHashCode);
        return idHashCode;
    }

    @Override
    public String toString() {
        return id.toString();
    }
}
