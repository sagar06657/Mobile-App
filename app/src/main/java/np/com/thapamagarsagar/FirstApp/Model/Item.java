package np.com.thapamagarsagar.FirstApp.Model;

public class Item {
    private String title;
    private String day;
    private String companyName;
    private String appliedBy;

    public Item(String title, String day, String companyName, String appliedBy) {
        this.title = title;
        this.day = day;
        this.companyName = companyName;
        this.appliedBy = appliedBy;
    }

    public Item() {
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getDay()
    {
        return day;
    }

    public void setDay(String day)
    {
        this.day = day;
    }

    public String getCompanyName()
    {
        return companyName;
    }

    public void setCompanyName(String companyName)
    {
        this.companyName = companyName;
    }

    public String getAppliedBy()
    {
        return appliedBy;
    }

    public void setAppliedBy(String appliedBy)
    {
        this.appliedBy = appliedBy;
    }
}
