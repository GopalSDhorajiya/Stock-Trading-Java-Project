package src.Enums;

public enum Company {
    TCS(1),
    RELIANCE(2),
    INFOSYS(3);

    private int id;
    Company(int id) {
        this.id = id;
    }
    public int getId() {
        return this.id;
    }
    public String getPath()
    {
        return  "./data/"+this.name().toLowerCase()+"_stock_values.txt";
    }
    public static Company getEnumbyId(int id)
    {
        for (Company company : Company.values())
        {
            if(company.getId() == id)
            {
                return  company;
            }
        }
        throw new IllegalArgumentException("Invalid status id: " + id);
    }
}
