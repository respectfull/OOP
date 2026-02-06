package domain;

public interface Buyer {
    public boolean isAdmin();
    public void addAddress(String address);
    public void deleteAddress(String address);
}
