import java.util.ArrayList;
import java.util.List;

public class Customer
{
    private final String ID;
    private String name;
    private String e_mail;
    private tags customerTags;
    private List<String> notes = new ArrayList<>();

    public Customer(String ID, String name)
    {
        this.ID = ID;
        this.name = name;
    }

    public Customer(String ID, String name, String e_mail, tags customerTags, List<String> notes)
    {
        this.ID = ID;
        this.name = name;
        this.e_mail = e_mail;
        this.customerTags = customerTags;
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "ID='" + ID + '\'' +
                ", name='" + name + '\'' +
                ", e_mail='" + e_mail + '\'' +
                ", customerTags=" + customerTags +
                ", notes=" + notes +
                '}';
    }

    public enum tags
    {
        NEW, VIP, BANNED
    }
    //<editor-fold desc="GnS">
    public void setName(String name) {
        this.name = name;
    }

    public String getE_mail() {
        return e_mail;
    }

    public void setE_mail(String e_mail) {
        this.e_mail = e_mail;
    }

    public tags getCustomerTags() {
        return customerTags;
    }

    public void setCustomerTags(tags customerTags) {
        this.customerTags = customerTags;
    }
//</editor-fold>
}

