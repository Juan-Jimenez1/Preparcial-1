package co.edu.uniquindio.poo.model;

public class Veterinario {
    private String name;
    private String adress;
    private String phone;

    private Veterinario(Builder builder) {
        this.name = builder.name;
        this.adress = builder.adress;
        this.phone = builder.phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public static class Builder {
        private String name;
        private String adress;
        private String phone;

        public Builder Name(String name) {
            this.name = name;
            return this;
        }

        public Builder adress(String adress) {
            this.adress = adress;
            return this;
        }
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Veterinario build() {
            return new Veterinario(this);
        }
    }

    @Override
    public String toString() {
        return name+"   "+adress+"   "+phone;
    }
}
