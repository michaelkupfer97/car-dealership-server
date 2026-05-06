package dealership.domain;

public class Customer {
    private final String id;
    private final String name;
    private String phone;

    public Customer(String id, String name, String phone) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        this.id = id;
        this.name = name;
        this.phone = phone;
    }


    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
    @Override
    public String toString(){
        return "Customer{ id: " + id +
                " name: " + name +
                " phone: " +phone +
                "}";
    }
}
