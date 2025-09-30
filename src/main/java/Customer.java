import java.util.*;

public class Customer
{
    private final String ID;
    private String name;
    private final Set<String> e_mails = new LinkedHashSet<String>();
    private tags customerTags;
    private List<String> notes = new ArrayList<>();

    public Customer(String ID, String name)
    {
        this.ID = ID;
        this.name = name;
    }

    public Customer(String ID, String name, tags customerTags, List<String> notes)
    {
        this.ID = ID;
        this.name = name;
        this.customerTags = customerTags;
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    public String printAllInfo() {
        return "Customer{" +
                "ID='" + ID + '\'' +
                ", name='" + name + '\'' +
                ", e_mail='" + e_mails + '\'' +
                ", customerTags=" + customerTags +
                ", notes=" + notes +
                '}';
    }


    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", ID='" + ID + '\'' +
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

    public void addEmail(String adress) {
        e_mails.add(adress);
    }

    public tags getCustomerTags() {
        return customerTags;
    }

    public void setCustomerTags(tags customerTags) {
        this.customerTags = customerTags;
    }
//</editor-fold>
}

