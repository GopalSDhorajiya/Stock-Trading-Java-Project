package src.Enums;

public enum Company {
    TCS ,
    RELIANCE,
    INFOSYS;

    public String getPath()
    {
        return  "./data/"+this.name().toLowerCase()+"_stock_values.txt";
    }
}
